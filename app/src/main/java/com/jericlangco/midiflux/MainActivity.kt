package com.jericlangco.midiflux

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private external fun nativeEngineStatus(): String
    private external fun nativeShutdown()

    companion object {
        init {
            System.loadLibrary("midiflux")
        }
    }

    override fun onDestroy() {
        nativeShutdown()
        super.onDestroy()
    }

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
            text = nativeEngineStatus()
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(tagline)
        root.addView(status)
        setContentView(root)
    }
}
