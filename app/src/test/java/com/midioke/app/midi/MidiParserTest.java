package com.midioke.app.midi;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.Test;

public class MidiParserTest {
    @Test
    public void parsesKaraokeLyricsTempoNotesAndNativeEvents() throws Exception {
        ParsedSong song = MidiParser.INSTANCE.parse(sampleMidi(), true);

        assertEquals("Regression Song", song.getTitle());
        assertEquals("Test Artist", song.getArtist());
        assertEquals(1, song.getMelody().size());
        assertEquals(60, song.getMelody().get(0).getKey());
        assertEquals(0L, song.getMelody().get(0).getStartMs());
        assertEquals(500L, song.getMelody().get(0).getEndMs());

        assertEquals(1, song.getLyrics().size());
        assertEquals("Hel lo!", song.getLyrics().get(0).getText());
        assertEquals(2, song.getLyrics().get(0).getSyl().size());

        assertEquals(1, song.getTimeSignatures().size());
        assertEquals(4, song.getTimeSignatures().get(0).getNumerator());
        assertEquals(4, song.getTimeSignatures().get(0).getDenominator());
        assertEquals(2, song.getEventTimes().length);
        assertEquals(2, song.getEventData().length);
        assertEquals(9, song.getEventData()[0] >>> 24);
        assertEquals(8, song.getEventData()[1] >>> 24);
        assertTrue(song.getDurationMs() >= 500L);
    }

    @Test
    public void nativeEventPackingMatchesMidiOkeForAllSupportedChannelMessages() throws Exception {
        ParsedSong song = MidiParser.INSTANCE.parse(sampleMidiWithChannelEvents(), true);
        int[] packed = song.getEventData();

        assertEquals(5, packed.length);
        assertEquals((9 << 24) | (60 << 8) | 100, packed[0]);
        assertEquals((12 << 24) | (1 << 16) | (5 << 8), packed[1]);
        assertEquals((11 << 24) | (2 << 16) | (7 << 8) | 99, packed[2]);
        assertEquals((14 << 24) | (3 << 16) | (1 << 8) | 2, packed[3]);
        assertEquals((8 << 24) | (60 << 8), packed[4]);
    }

    @Test
    public void canSkipNativeEventArrayGeneration() throws Exception {
        ParsedSong song = MidiParser.INSTANCE.parse(sampleMidi(), false);
        assertEquals(1, song.getMelody().size());
        assertEquals(0, song.getEventTimes().length);
        assertEquals(0, song.getEventData().length);
    }

    @Test
    public void rejectsNonMidiInput() {
        assertThrows(IllegalArgumentException.class,
                () -> MidiParser.INSTANCE.parse(new byte[] {1, 2, 3}, true));
    }

    @Test
    public void rejectsFormatTwoInsteadOfMergingIndependentSequences() throws Exception {
        byte[] midi = sampleMidi();
        midi[9] = 2;
        assertThrows(IllegalArgumentException.class,
                () -> MidiParser.INSTANCE.parse(midi, true));
    }

    @Test
    public void rejectsFormatZeroWithMultipleDeclaredTracks() throws Exception {
        byte[] midi = sampleMidi();
        midi[11] = 2;
        assertThrows(IllegalArgumentException.class,
                () -> MidiParser.INSTANCE.parse(midi, true));
    }

    @Test
    public void rejectsInvalidSmpteFrameRateCode() throws Exception {
        byte[] midi = sampleMidi();
        midi[12] = (byte) 0xE4; // -28 fps is not a valid SMF SMPTE rate.
        midi[13] = 40;
        assertThrows(IllegalArgumentException.class,
                () -> MidiParser.INSTANCE.parse(midi, true));
    }

    @Test
    public void acceptsValidSmpteTimeDivision() throws Exception {
        byte[] midi = sampleMidi();
        midi[12] = (byte) 0xE7; // -25 fps.
        midi[13] = 40;
        ParsedSong song = MidiParser.INSTANCE.parse(midi, true);
        assertTrue(song.getDurationMs() > 0L);
    }

    @Test
    public void rejectsVariableLengthQuantitiesLongerThanFourBytes() throws Exception {
        byte[] original = sampleMidi();
        byte[] malformed = new byte[original.length + 3];
        System.arraycopy(original, 0, malformed, 0, 22);
        malformed[22] = (byte) 0x81;
        malformed[23] = (byte) 0x80;
        malformed[24] = (byte) 0x80;
        malformed[25] = (byte) 0x80;
        System.arraycopy(original, 23, malformed, 26, original.length - 23);
        int originalTrackLength = ((original[18] & 255) << 24)
                | ((original[19] & 255) << 16)
                | ((original[20] & 255) << 8) | (original[21] & 255);
        ByteArrayOutputStream length = new ByteArrayOutputStream();
        writeU32(length, originalTrackLength + 3);
        byte[] encodedLength = length.toByteArray();
        System.arraycopy(encodedLength, 0, malformed, 18, 4);
        assertThrows(IllegalArgumentException.class,
                () -> MidiParser.INSTANCE.parse(malformed, true));
    }

    private static byte[] sampleMidiWithChannelEvents() throws IOException {
        ByteArrayOutputStream track = new ByteArrayOutputStream();
        meta(track, 0, 0x51, new byte[] {0x07, (byte) 0xA1, 0x20});
        track.write(0);
        track.write(0x90);
        track.write(60);
        track.write(100);
        track.write(0);
        track.write(0xC1);
        track.write(5);
        track.write(0);
        track.write(0xB2);
        track.write(7);
        track.write(99);
        track.write(0);
        track.write(0xE3);
        track.write(1);
        track.write(2);
        writeVlq(track, 96);
        track.write(0x80);
        track.write(60);
        track.write(0);
        meta(track, 0, 0x2f, new byte[0]);

        ByteArrayOutputStream midi = new ByteArrayOutputStream();
        midi.write("MThd".getBytes(StandardCharsets.US_ASCII));
        writeU32(midi, 6);
        writeU16(midi, 0);
        writeU16(midi, 1);
        writeU16(midi, 96);
        midi.write("MTrk".getBytes(StandardCharsets.US_ASCII));
        writeU32(midi, track.size());
        track.writeTo(midi);
        return midi.toByteArray();
    }

    private static byte[] sampleMidi() throws IOException {
        ByteArrayOutputStream track = new ByteArrayOutputStream();
        meta(track, 0, 0x51, new byte[] {0x07, (byte) 0xA1, 0x20});
        meta(track, 0, 0x58, new byte[] {4, 2, 24, 8});
        meta(track, 0, 0x01, "@TRegression Song".getBytes(StandardCharsets.UTF_8));
        meta(track, 0, 0x01, "@ATest Artist".getBytes(StandardCharsets.UTF_8));
        meta(track, 0, 0x05, "Hel".getBytes(StandardCharsets.UTF_8));
        track.write(0);
        track.write(0x90);
        track.write(60);
        track.write(100);
        meta(track, 96, 0x05, "lo!".getBytes(StandardCharsets.UTF_8));
        track.write(0);
        track.write(0x80);
        track.write(60);
        track.write(0);
        meta(track, 0, 0x2f, new byte[0]);

        ByteArrayOutputStream midi = new ByteArrayOutputStream();
        midi.write("MThd".getBytes(StandardCharsets.US_ASCII));
        writeU32(midi, 6);
        writeU16(midi, 0);
        writeU16(midi, 1);
        writeU16(midi, 96);
        midi.write("MTrk".getBytes(StandardCharsets.US_ASCII));
        writeU32(midi, track.size());
        track.writeTo(midi);
        return midi.toByteArray();
    }

    private static void meta(ByteArrayOutputStream out, int delta, int type, byte[] payload)
            throws IOException {
        writeVlq(out, delta);
        out.write(0xff);
        out.write(type);
        writeVlq(out, payload.length);
        out.write(payload);
    }

    private static void writeVlq(ByteArrayOutputStream out, int value) {
        int buffer = value & 0x7f;
        while ((value >>>= 7) > 0) buffer = (buffer << 8) | ((value & 0x7f) | 0x80);
        while (true) {
            out.write(buffer & 0xff);
            if ((buffer & 0x80) != 0) buffer >>>= 8;
            else break;
        }
    }

    private static void writeU16(ByteArrayOutputStream out, int value) {
        out.write((value >>> 8) & 0xff);
        out.write(value & 0xff);
    }

    private static void writeU32(ByteArrayOutputStream out, int value) {
        out.write((value >>> 24) & 0xff);
        out.write((value >>> 16) & 0xff);
        out.write((value >>> 8) & 0xff);
        out.write(value & 0xff);
    }
}
