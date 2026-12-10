package com.jericlangco.midiflux

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var nativeLoaded = false

    private external fun nativeEngineStatus(): String
    private external fun nativeShutdown()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val background = Color.rgb(12, 18, 34)
        val accent = Color.rgb(91, 213, 255)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "MidiFlux"
            textSize = 34f
            setTextColor(accent)
            gravity = Gravity.CENTER
        }

        val tagline = TextView(this).apply {
            text = "Your Music. Your Universe."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }

        val status = TextView(this).apply {
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(tagline)
        root.addView(status)
        setContentView(root)

        status.text = try {
            // Load FluidSynth before MidiFlux because libmidiflux.so depends on it.\n            System.loadLibrary("fluidsynth")\n            System.loadLibrary("midiflux")
            nativeLoaded = true
            nativeEngineStatus()
        } catch (error: Throwable) {
            "Native startup error: ${error.javaClass.simpleName}\n${error.message ?: "No additional details"}"
        }
    }

    override fun onDestroy() {
        if (nativeLoaded) {
            try {
                nativeShutdown()
            } catch (_: Throwable) {
                // Avoid a native cleanup error crashing Activity shutdown.
            }
        }
        super.onDestroy()
    }
}
