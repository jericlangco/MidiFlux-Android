package com.midiflux.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.midioke.app.midi.MidiZipLibrary;

import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Locale;

public final class MidiLibraryDownloadWorker extends Worker {
    public static final String KEY_MANIFEST_URL = "manifest_url";
    public static final String KEY_PROGRESS = "progress";
    public static final String KEY_STATUS = "status";
    private static final String CHANNEL_ID = "midiflux_library_download";
    private static final int NOTIFICATION_ID = 4817;
    private static final long MAX_ARCHIVE_BYTES = 2L * 1024L * 1024L * 1024L;
    private static final int CONNECT_TIMEOUT_MS = 20000;
    private static final int READ_TIMEOUT_MS = 30000;

    public MidiLibraryDownloadWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        String manifestUrl = getInputData().getString(KEY_MANIFEST_URL);
        File staging = null;
        try {
            setForegroundAsync(getForegroundInfo()).get();
            if (manifestUrl == null || !manifestUrl.startsWith("https://")) {
                throw new IllegalArgumentException("Enter a valid HTTPS manifest URL.");
            }
            setProgressAsync(new Data.Builder().putInt(KEY_PROGRESS, 0).putString(KEY_STATUS, "Checking library manifest").build());
            JSONObject manifest = fetchManifest(manifestUrl);
            if (manifest.optInt("schemaVersion", -1) != 1) throw new IllegalArgumentException("Unsupported library manifest version.");
            String archiveUrl = manifest.optString("archiveUrl", "");
            long expectedSize = manifest.optLong("archiveSizeBytes", -1L);
            String expectedHash = manifest.optString("archiveSha256", "").toLowerCase(Locale.ROOT);
            if (!archiveUrl.startsWith("https://")) throw new IllegalArgumentException("The library archive URL must use HTTPS.");
            if (expectedSize <= 0 || expectedSize > MAX_ARCHIVE_BYTES) throw new IllegalArgumentException("The archive size is invalid or exceeds 2 GB.");
            if (!expectedHash.matches("[0-9a-f]{64}")) throw new IllegalArgumentException("The manifest SHA-256 value is invalid.");

            File folder = new File(getApplicationContext().getFilesDir(), "midiflux-download");
            if (!folder.exists() && !folder.mkdirs()) throw new IllegalStateException("Could not create download folder.");
            staging = new File(folder, "library-" + getId() + ".part");
            downloadArchive(archiveUrl, staging, expectedSize);
            String actualHash = sha256(staging);
            if (!expectedHash.equals(actualHash)) throw new IllegalStateException("SHA-256 verification failed. The existing offline library was kept.");
            String libraryName = manifest.optString("libraryName", "MidiFlux MIDI Library");
            MidiZipLibrary.registerVerifiedArchive(getApplicationContext(), staging, libraryName + ".zip", expectedSize, expectedHash);
            setProgressAsync(new Data.Builder().putInt(KEY_PROGRESS, 100).putString(KEY_STATUS, "Library saved for offline use").build());
            return Result.success(new Data.Builder().putString(KEY_STATUS, "Library downloaded and verified").build());
        } catch (Exception error) {
            setProgressAsync(new Data.Builder().putInt(KEY_PROGRESS, 0).putString(KEY_STATUS, error.getMessage() == null ? "Library download failed" : error.getMessage()).build());
            return Result.failure(new Data.Builder().putString(KEY_STATUS, error.getMessage() == null ? "Library download failed" : error.getMessage()).build());
        } finally {
            if (staging != null && staging.exists()) staging.delete();
        }
    }

    private JSONObject fetchManifest(String address) throws Exception {
        HttpURLConnection connection = openHttps(address);
        try {
            connection.setRequestProperty("Accept", "application/json");
            int code = connection.getResponseCode();
            if (!"https".equalsIgnoreCase(connection.getURL().getProtocol())) throw new IllegalStateException("Manifest redirect must remain on HTTPS.");
            if (code < 200 || code >= 300) throw new IllegalStateException("Manifest request failed (HTTP " + code + ").");
            long length = connection.getContentLengthLong();
            if (length > 1024 * 1024) throw new IllegalStateException("Manifest is larger than 1 MB.");
            try (InputStream input = connection.getInputStream();
                 java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream()) {
                byte[] buffer = new byte[8192];
                int count;
                int lastReportedProgress = -1;
                while ((count = input.read(buffer)) != -1) {
                    if (output.size() + count > 1024 * 1024) throw new IllegalStateException("Manifest is larger than 1 MB.");
                    output.write(buffer, 0, count);
                }
                return new JSONObject(output.toString("UTF-8"));
            }
        } finally {
            connection.disconnect();
        }
    }

    private void downloadArchive(String address, File destination, long expectedSize) throws Exception {
        HttpURLConnection connection = openHttps(address);
        try {
            connection.setRequestProperty("Accept", "application/zip, application/octet-stream");
            int code = connection.getResponseCode();
            if (!"https".equalsIgnoreCase(connection.getURL().getProtocol())) throw new IllegalStateException("Archive redirect must remain on HTTPS.");
            if (code < 200 || code >= 300) throw new IllegalStateException("Archive download failed (HTTP " + code + ").");
            long contentLength = connection.getContentLengthLong();
            if (contentLength >= 0 && contentLength != expectedSize) throw new IllegalStateException("Archive size does not match the manifest.");
            try (InputStream input = connection.getInputStream();
                 FileOutputStream output = new FileOutputStream(destination)) {
                byte[] buffer = new byte[65536];
                long total = 0;
                int count;
                int lastReportedProgress = -1;
                while ((count = input.read(buffer)) != -1) {
                    if (isStopped()) throw new InterruptedException("Download cancelled.");
                    total += count;
                    if (total > expectedSize || total > MAX_ARCHIVE_BYTES) throw new IllegalStateException("Downloaded archive exceeds its declared size.");
                    output.write(buffer, 0, count);
                    int progress = (int) Math.min(99L, total * 100L / expectedSize);
                    if (progress != lastReportedProgress) {
                        lastReportedProgress = progress;
                        setProgressAsync(new Data.Builder().putInt(KEY_PROGRESS, progress).putString(KEY_STATUS, "Downloading MIDI library").build());
                        updateNotification(progress, "Downloading MIDI library");
                    }
                }
                output.getFD().sync();
                if (total != expectedSize) throw new IllegalStateException("Downloaded archive size does not match the manifest.");
            }
        } finally {
            connection.disconnect();
        }
    }

    private HttpURLConnection openHttps(String address) throws Exception {
        URL current = new URL(address);
        for (int redirects = 0; redirects <= 5; redirects++) {
            if (!"https".equalsIgnoreCase(current.getProtocol())) {
                throw new IllegalArgumentException("Only HTTPS connections and HTTPS redirects are allowed.");
            }
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(CONNECT_TIMEOUT_MS);
            connection.setReadTimeout(READ_TIMEOUT_MS);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestProperty("User-Agent", "MidiFlux-Android");

            int status = connection.getResponseCode();
            boolean redirect = status == HttpURLConnection.HTTP_MOVED_PERM
                    || status == HttpURLConnection.HTTP_MOVED_TEMP
                    || status == HttpURLConnection.HTTP_SEE_OTHER
                    || status == 307 || status == 308;
            if (!redirect) return connection;

            String location = connection.getHeaderField("Location");
            connection.disconnect();
            if (location == null || location.trim().isEmpty()) {
                throw new IllegalStateException("HTTPS redirect did not include a destination.");
            }
            current = new URL(current, location);
            if (!"https".equalsIgnoreCase(current.getProtocol())) {
                throw new IllegalStateException("Redirects to non-HTTPS destinations are blocked.");
            }
        }
        throw new IllegalStateException("Too many HTTPS redirects.");
    }

    private String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[65536];
            int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        StringBuilder result = new StringBuilder(64);
        for (byte value : digest.digest()) result.append(String.format(Locale.ROOT, "%02x", value & 0xff));
        return result.toString();
    }

    @NonNull
    @Override
    public ForegroundInfo getForegroundInfo() {
        createNotificationChannel();
        Notification notification = notification(0, "Preparing MIDI library download");
        return new ForegroundInfo(NOTIFICATION_ID, notification);
    }

    private void updateNotification(int progress, String message) {
        createNotificationChannel();
        NotificationManager manager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(NOTIFICATION_ID, notification(progress, message));
    }

    private Notification notification(int progress, String message) {
        return new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setSmallIcon(android.R.drawable.stat_sys_download)
                .setContentTitle("MidiFlux library")
                .setContentText(message)
                .setOngoing(progress < 100)
                .setOnlyAlertOnce(true)
                .setProgress(100, progress, progress == 0)
                .build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager manager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
            if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                manager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, "MIDI library downloads", NotificationManager.IMPORTANCE_LOW));
            }
        }
    }
}