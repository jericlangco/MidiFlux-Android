package com.midiflux.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import com.midioke.app.audio.NativeSynth
import java.io.File

class MainActivity : Activity() {

    @Volatile
    private var activityDestroyed = false
    private var nativeReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(12, 18, 34))
        }

        val title = TextView(this).apply {
            text = "MidiFlux"
            textSize = 34f
            setTextColor(Color.rgb(91, 213, 255))
            gravity = Gravity.CENTER
        }

        val tagline = TextView(this).apply {
            text = "Your Music. Your Universe."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 20)
        }

        val developer = TextView(this).apply {
            text = "Developed by Jeric Langco"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 28)
        }

        val status = TextView(this).apply {
            text = "Initializing original MIDI engine and SoundFont…"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(tagline)
        root.addView(developer)
        root.addView(status)
        setContentView(root)

        Thread {
            try {
                val soundFont = File(filesDir, "Classic_Karaoke.sf2")
                if (!soundFont.exists() || soundFont.length() != SOUND_FONT_SIZE) {
                    assets.open("soundfonts/Classic_Karaoke.sf2").use { input ->
                        soundFont.outputStream().use { output -> input.copyTo(output) }
                    }
                }
                check(soundFont.length() == SOUND_FONT_SIZE) {
                    "SoundFont copy is incomplete (${soundFont.length()} bytes)."
                }

                val synth = NativeSynth.INSTANCE
                synth.setup(44_100)
                check(synth.loadSoundFont(soundFont.absolutePath)) {
                    "The original native engine could not load Classic_Karaoke.sf2."
                }

                runOnUiThread {
                    if (activityDestroyed) {
                        synth.release()
                    } else {
                        nativeReady = true
                        status.text = "Original native engine loaded. Classic Karaoke SoundFont is ready.\n\nMIDI parsing and audio playback integration are next."
                    }
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    if (!activityDestroyed) {
                        status.text = "Native engine test failed: ${error.javaClass.simpleName}\n${error.message ?: "No additional details"}"
                    }
                }
            }
        }.start()
    }

    override fun onDestroy() {
        activityDestroyed = true
        if (nativeReady) {
            try {
                NativeSynth.INSTANCE.release()
            } catch (_: Throwable) {
                // Keep Activity shutdown safe if native cleanup reports an error.
            }
        }
        super.onDestroy()
    }

    private companion object {
        const val SOUND_FONT_SIZE = 18_371_156L
    }
}
