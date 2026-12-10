package com.midioke.app.midi;

import android.content.Context;
import android.net.Uri;

import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Read-only ZIP-backed MIDI library for offline song collections.
 * The source archive is copied into app cache so Zip4j can seek safely.
 */
public final class MidiZipLibrary implements AutoCloseable {
    private static final long MAX_ARCHIVE_BYTES = 2L * 1024L * 1024L * 1024L;
    private static final long MAX_SONG_BYTES = 64L * 1024L * 1024L;
    private static final int MAX_SONGS = 100_000;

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

    private final File archiveFile;
    private final ZipFile zipFile;
    private final List<Entry> entries;

    private MidiZipLibrary(File archiveFile) throws ZipException, IOException {
        this.archiveFile = archiveFile;
        this.zipFile = new ZipFile(archiveFile);
        if (!zipFile.isValidZipFile()) throw new IOException("The selected file is not a valid ZIP archive");
        ArrayList<Entry> found = new ArrayList<>();
        for (FileHeader header : zipFile.getFileHeaders()) {
            if (header == null || header.isDirectory() || header.isEncrypted()) continue;
            String name = header.getFileName();
            if (name == null) continue;
            String lower = name.toLowerCase(java.util.Locale.ROOT);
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
        if (context == null || uri == null) throw new IllegalArgumentException("Context and URI are required");
        File directory = new File(context.getCacheDir(), "midiflux-archives");
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Could not create the temporary archive folder");
        }
        File archive = File.createTempFile("midiflux-", ".zip", directory);
        boolean success = false;
        try (InputStream input = context.getContentResolver().openInputStream(uri);
             FileOutputStream output = new FileOutputStream(archive)) {
            if (input == null) throw new IOException("Could not open the selected ZIP file");
            byte[] buffer = new byte[32768];
            long total = 0;
            int count;
            while ((count = input.read(buffer)) != -1) {
                total += count;
                if (total > MAX_ARCHIVE_BYTES) throw new IOException("ZIP archive exceeds the 2 GB safety limit");
                output.write(buffer, 0, count);
            }
            output.getFD().sync();
            success = true;
        } finally {
            if (!success) archive.delete();
        }
        try {
            return new MidiZipLibrary(archive);
        } catch (IOException | RuntimeException error) {
            archive.delete();
            throw error;
        }
    }

    public List<Entry> getEntries() {
        return entries;
    }

    public byte[] read(Entry entry) throws IOException {
        if (entry == null || !entries.contains(entry)) throw new IllegalArgumentException("Song is not in this archive");
        if (entry.getSize() > MAX_SONG_BYTES) throw new IOException("MIDI file exceeds the 64 MB safety limit");
        try (InputStream input = zipFile.getInputStream(entry.header)) {
            java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream((int) entry.getSize());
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
        archiveFile.delete();
    }
}
