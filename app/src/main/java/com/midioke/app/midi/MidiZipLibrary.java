package com.midioke.app.midi;

import android.content.Context;
import android.net.Uri;

import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public final class MidiZipLibrary implements AutoCloseable {
    private static final long MAX_ARCHIVE_BYTES = 2L * 1024L * 1024L * 1024L;
    private static final long MAX_SONG_BYTES = 64L * 1024L * 1024L;
    private static final int MAX_SONGS = 100_000;
    private static final String INDEX_FILE = "library-index.json";

    public static final class Entry {
        private final String name;
        private final String path;
        private final long size;
        private final FileHeader header;

        private Entry(FileHeader header) {
            this.header = header;
            this.path = header.getFileName();
            int slash = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
            this.name = slash >= 0 ? path.substring(slash + 1) : path;
            this.size = header.getUncompressedSize();
        }

        public String getName() { return name; }
        public String getPath() { return path; }
        public long getSize() { return size; }
    }

    public static final class StoredArchive {
        private final String hash;
        private final String name;
        private final String path;
        private final int songCount;
        private final long importedAt;

        private StoredArchive(JSONObject json) {
            hash = json.optString("sha256");
            name = json.optString("name");
            path = json.optString("path");
            songCount = json.optInt("songCount");
            importedAt = json.optLong("importedAt");
        }

        public String getHash() { return hash; }
        public String getName() { return name; }
        public String getPath() { return path; }
        public int getSongCount() { return songCount; }
        public long getImportedAt() { return importedAt; }
    }

    private final File archiveFile;
    private final ZipFile zipFile;
    private final List<Entry> entries;
    private final boolean deleteOnClose;

    private MidiZipLibrary(File archiveFile, boolean deleteOnClose) throws ZipException, IOException {
        this.archiveFile = archiveFile;
        this.deleteOnClose = deleteOnClose;
        this.zipFile = new ZipFile(archiveFile);
        if (!zipFile.isValidZipFile()) throw new IOException("The selected file is not a valid ZIP archive");
        ArrayList<Entry> found = new ArrayList<>();
        for (FileHeader header : zipFile.getFileHeaders()) {
            if (header == null || header.isDirectory() || header.isEncrypted()) continue;
            String name = header.getFileName();
            if (name == null) continue;
            String lower = name.toLowerCase(Locale.ROOT);
            if (!(lower.endsWith(".mid") || lower.endsWith(".midi") || lower.endsWith(".kar"))) continue;
            long size = header.getUncompressedSize();
            if (size <= 0 || size > MAX_SONG_BYTES) continue;
            found.add(new Entry(header));
            if (found.size() >= MAX_SONGS) break;
        }
        found.sort(Comparator.comparing(Entry::getPath, String.CASE_INSENSITIVE_ORDER));
        this.entries = Collections.unmodifiableList(found);
    }

    public static MidiZipLibrary open(Context context, Uri uri) throws IOException {
        File directory = new File(context.getCacheDir(), "midiflux-archives");
        if (!directory.exists() && !directory.mkdirs()) throw new IOException("Could not create temporary archive folder");
        File archive = File.createTempFile("midiflux-", ".zip", directory);
        boolean success = false;
        try (InputStream input = context.getContentResolver().openInputStream(uri);
             FileOutputStream output = new FileOutputStream(archive)) {
            if (input == null) throw new IOException("Could not open the selected ZIP file");
            copyLimited(input, output);
            output.getFD().sync();
            success = true;
        } finally {
            if (!success) archive.delete();
        }
        try {
            return new MidiZipLibrary(archive, true);
        } catch (IOException | RuntimeException error) {
            archive.delete();
            throw error;
        }
    }

    public static MidiZipLibrary importPersistent(Context context, Uri uri) throws IOException {
        File directory = libraryDirectory(context);
        File staging = File.createTempFile("import-", ".part", directory);
        MessageDigest digest = sha256();
        boolean success = false;
        try (InputStream input = context.getContentResolver().openInputStream(uri);
             FileOutputStream output = new FileOutputStream(staging)) {
            if (input == null) throw new IOException("Could not open the selected ZIP file");
            byte[] buffer = new byte[32768];
            long total = 0;
            int count;
            while ((count = input.read(buffer)) != -1) {
                total += count;
                if (total > MAX_ARCHIVE_BYTES) throw new IOException("ZIP archive exceeds the 2 GB safety limit");
                digest.update(buffer, 0, count);
                output.write(buffer, 0, count);
            }
            output.getFD().sync();
            success = true;
        } finally {
            if (!success) staging.delete();
        }

        String hash = hex(digest.digest());
        File stored = new File(directory, hash + ".zip");
        if (stored.isFile() && fileMatchesHash(stored, hash)) {
            staging.delete();
        } else {
            if (stored.exists() && !stored.delete()) {
                staging.delete();
                throw new IOException("Could not replace a damaged saved archive");
            }
            if (!staging.renameTo(stored)) {
                try (FileInputStream input = new FileInputStream(staging);
                     FileOutputStream output = new FileOutputStream(stored)) {
                    copyLimited(input, output);
                    output.getFD().sync();
                } finally {
                    staging.delete();
                }
            }
            if (!fileMatchesHash(stored, hash)) {
                stored.delete();
                throw new IOException("Saved archive failed its SHA-256 verification");
            }
        }

        MidiZipLibrary library;
        try {
            library = new MidiZipLibrary(stored, false);
            if (library.getEntries().isEmpty()) {
                library.close();
                stored.delete();
                throw new IOException("The selected ZIP contains no supported MIDI or KAR songs");
            }
        } catch (IOException | RuntimeException error) {
            stored.delete();
            throw error;
        }
        String displayName = queryDisplayName(context, uri);
        try {
            JSONObject record = new JSONObject();
            record.put("sha256", hash);
            record.put("name", displayName);
            record.put("path", stored.getAbsolutePath());
            record.put("songCount", library.getEntries().size());
            record.put("importedAt", System.currentTimeMillis());
            recordArchive(directory, new StoredArchive(record));
        } catch (org.json.JSONException error) {
            library.close();
            throw new IOException("Could not create offline library index entry", error);
        }
        return library;
    }

    public static List<StoredArchive> listStored(Context context) throws IOException {
        File index = new File(libraryDirectory(context), INDEX_FILE);
        if (!index.isFile()) return Collections.emptyList();
        try {
            JSONArray array = new JSONArray(readText(index));
            ArrayList<StoredArchive> result = new ArrayList<>();
            File directory = libraryDirectory(context).getCanonicalFile();
            for (int i = 0; i < array.length(); i++) {
                StoredArchive archive = new StoredArchive(array.getJSONObject(i));
                String hash = archive.getHash();
                if (hash == null || !hash.matches("[0-9a-f]{64}")) continue;
                File expected = new File(directory, hash + ".zip").getCanonicalFile();
                File supplied = new File(archive.getPath()).getCanonicalFile();
                if (expected.equals(supplied) && expected.isFile()) result.add(archive);
            }
            result.sort((a, b) -> Long.compare(b.getImportedAt(), a.getImportedAt()));
            return Collections.unmodifiableList(result);
        } catch (Exception error) {
            throw new IOException("Could not read the saved MIDI library index", error);
        }
    }

    public static MidiZipLibrary openStored(Context context, StoredArchive archive) throws IOException {
        if (archive == null) throw new IllegalArgumentException("A saved archive is required");
        String hash = archive.getHash();
        if (hash == null || !hash.matches("[0-9a-f]{64}")) {
            throw new IOException("Saved library has an invalid SHA-256 identifier");
        }
        File expected = new File(libraryDirectory(context), hash + ".zip");
        File supplied = new File(archive.getPath());
        if (!supplied.getCanonicalFile().equals(expected.getCanonicalFile())
                || !fileMatchesHash(expected, hash)) {
            throw new IOException("Saved ZIP archive is missing, damaged, or has an invalid path");
        }
        try {
            return new MidiZipLibrary(expected, false);
        } catch (ZipException error) {
            throw new IOException("Could not open saved ZIP archive", error);
        }
    }

    private static File libraryDirectory(Context context) throws IOException {
        File directory = new File(context.getFilesDir(), "midiflux-library");
        if (!directory.exists() && !directory.mkdirs()) throw new IOException("Could not create offline library folder");
        return directory;
    }

    private static void recordArchive(File directory, StoredArchive archive) throws IOException {
        File index = new File(directory, INDEX_FILE);
        JSONArray records;
        try {
            records = index.isFile() ? new JSONArray(readText(index)) : new JSONArray();
            JSONArray updated = new JSONArray();
            for (int i = 0; i < records.length(); i++) {
                JSONObject item = records.getJSONObject(i);
                if (!archive.getHash().equals(item.optString("sha256"))) updated.put(item);
            }
            updated.put(new JSONObject()
                    .put("sha256", archive.getHash())
                    .put("name", archive.getName())
                    .put("path", archive.getPath())
                    .put("songCount", archive.getSongCount())
                    .put("importedAt", archive.getImportedAt()));
            File temporary = new File(directory, INDEX_FILE + ".tmp");
            try {
                try (FileOutputStream output = new FileOutputStream(temporary)) {
                    output.write(updated.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    output.getFD().sync();
                }
                try {
                    java.nio.file.Files.move(temporary.toPath(), index.toPath(),
                            java.nio.file.StandardCopyOption.ATOMIC_MOVE,
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                } catch (java.nio.file.AtomicMoveNotSupportedException unsupported) {
                    java.nio.file.Files.move(temporary.toPath(), index.toPath(),
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                if (temporary.exists()) temporary.delete();
            }
        } catch (IOException error) {
            throw error;
        } catch (Exception error) {
            throw new IOException("Could not update offline library index", error);
        }
    }

    private static String readText(File file) throws IOException {
        try (FileInputStream input = new FileInputStream(file);
             java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            return output.toString("UTF-8");
        }
    }

    private static String queryDisplayName(Context context, Uri uri) {
        String name = uri.getLastPathSegment();
        try (android.database.Cursor cursor = context.getContentResolver().query(uri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                if (index >= 0) name = cursor.getString(index);
            }
        } catch (Exception ignored) { }
        return name == null || name.trim().isEmpty() ? "MIDI Library.zip" : name;
    }

    private static void copyLimited(InputStream input, FileOutputStream output) throws IOException {
        byte[] buffer = new byte[32768];
        long total = 0;
        int count;
        while ((count = input.read(buffer)) != -1) {
            total += count;
            if (total > MAX_ARCHIVE_BYTES) throw new IOException("ZIP archive exceeds the 2 GB safety limit");
            output.write(buffer, 0, count);
        }
    }

    private static MessageDigest sha256() throws IOException {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (Exception error) { throw new IOException("SHA-256 is unavailable", error); }
    }

    private static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) out.append(String.format(Locale.ROOT, "%02x", value & 0xff));
        return out.toString();
    }

    private static boolean fileMatchesHash(File file, String expectedHash) throws IOException {
        if (!file.isFile() || file.length() <= 0 || file.length() > MAX_ARCHIVE_BYTES) return false;
        MessageDigest digest = sha256();
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[32768];
            int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        return expectedHash.equals(hex(digest.digest()));
    }

    private static boolean fileMatches(File file, long expectedSize, String expectedHash) throws IOException {
        if (!file.isFile() || file.length() != expectedSize) return false;
        MessageDigest digest = sha256();
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[32768];
            int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        return expectedHash.equals(hex(digest.digest()));
    }

    public static void registerVerifiedArchive(Context context, File source, String displayName, long expectedSize, String expectedHash) throws IOException {
        if (source == null || !source.isFile() || expectedSize <= 0 || expectedSize > MAX_ARCHIVE_BYTES) {
            throw new IOException("Downloaded archive is missing or has an invalid size");
        }
        MessageDigest digest = sha256();
        long total = 0;
        try (InputStream input = new FileInputStream(source)) {
            byte[] buffer = new byte[32768];
            int count;
            while ((count = input.read(buffer)) != -1) {
                total += count;
                if (total > MAX_ARCHIVE_BYTES) throw new IOException("Downloaded archive exceeds the 2 GB safety limit");
                digest.update(buffer, 0, count);
            }
        }
        if (total != expectedSize || !expectedHash.equals(hex(digest.digest()))) {
            throw new IOException("Downloaded archive failed size or SHA-256 verification");
        }

        File directory = libraryDirectory(context);
        File stored = new File(directory, expectedHash + ".zip");
        File staging = File.createTempFile("download-", ".part", directory);
        boolean installed = false;
        MidiZipLibrary library = null;
        try {
            if (stored.isFile() && fileMatches(stored, expectedSize, expectedHash)) {
                // A verified copy is already present; reuse it without rewriting.
                staging.delete();
            } else {
                if (stored.exists() && !stored.delete()) throw new IOException("Could not replace a damaged saved archive");
                try (FileInputStream input = new FileInputStream(source);
                     FileOutputStream output = new FileOutputStream(staging)) {
                    copyLimited(input, output);
                    output.getFD().sync();
                }
                if (!fileMatches(staging, expectedSize, expectedHash)) {
                    throw new IOException("Saved archive failed its final SHA-256 verification");
                }
                if (!staging.renameTo(stored)) {
                    throw new IOException("Could not atomically install the downloaded archive");
                }
                installed = true;
            }

            library = new MidiZipLibrary(stored, false);
            if (library.getEntries().isEmpty()) throw new IOException("The downloaded ZIP contains no supported MIDI songs");
            JSONObject record = new JSONObject();
            record.put("sha256", expectedHash);
            record.put("name", displayName == null || displayName.trim().isEmpty() ? "MidiFlux MIDI Library.zip" : displayName);
            record.put("path", stored.getAbsolutePath());
            record.put("songCount", library.getEntries().size());
            record.put("importedAt", System.currentTimeMillis());
            recordArchive(directory, new StoredArchive(record));
        } catch (org.json.JSONException error) {
            if (installed) stored.delete();
            throw new IOException("Could not create offline library index entry", error);
        } catch (IOException | RuntimeException error) {
            if (installed) stored.delete();
            throw error;
        } finally {
            if (library != null) library.close();
            if (staging.exists()) staging.delete();
        }
    }

    public List<Entry> getEntries() { return entries; }

    public byte[] read(Entry entry) throws IOException {
        if (entry == null || !entries.contains(entry)) throw new IllegalArgumentException("Song is not in this archive");
        if (entry.getSize() > MAX_SONG_BYTES) throw new IOException("MIDI file exceeds the 64 MB safety limit");
        try (InputStream input = zipFile.getInputStream(entry.header);
             java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream((int) entry.getSize())) {
            byte[] buffer = new byte[16384];
            int count;
            long total = 0;
            while ((count = input.read(buffer)) != -1) {
                total += count;
                if (total > MAX_SONG_BYTES) throw new IOException("Expanded MIDI exceeds the 64 MB safety limit");
                output.write(buffer, 0, count);
            }
            return output.toByteArray();
        } catch (ZipException error) {
            throw new IOException("Could not read MIDI from ZIP archive", error);
        }
    }

    @Override
    public void close() {
        if (deleteOnClose) archiveFile.delete();
    }
}
