package com.midiflux.app

import android.app.AlertDialog
import android.content.Intent
import android.provider.OpenableColumns
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.AdapterView
import android.widget.ScrollView
import android.widget.CheckBox
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.midiflux.app.MidiLibraryDownloadWorker
import com.midioke.app.audio.SynthEngine
import com.midioke.app.audio.Equalizer
import com.midioke.app.audio.Chorus
import com.midioke.app.audio.Reverb
import com.midioke.app.audio.Clarity
import com.midioke.app.audio.DynamicsProcessor
import com.midioke.app.audio.StereoBalance
import com.midioke.app.audio.Mixer
import com.midioke.app.midi.MidiParser
import com.midioke.app.midi.MidiZipLibrary
import com.midioke.app.midi.ParsedSong
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class MainActivity : ComponentActivity() {
    private val worker: ExecutorService = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())

    private var engine: SynthEngine? = null
    private var currentSong: ParsedSong? = null
    private var zipLibrary: MidiZipLibrary? = null
    private var statusView: TextView? = null
    private var songView: TextView? = null
    private var playButton: Button? = null
    private var seekBar: SeekBar? = null
    private var timeView: TextView? = null
    private var loading = false
    private var userSeeking = false

    private val progressUpdater = object : Runnable {
        override fun run() {
            val player = engine
            val song = currentSong
            if (player != null && song != null && !userSeeking) {
                val duration = song.getDurationMs().coerceAtLeast(1L)
                val position = player.positionMs().coerceIn(0L, duration)
                seekBar?.progress = ((position * 1000L) / duration).toInt()
                timeView?.text = "${formatTime(position)} / ${formatTime(duration)}"
                playButton?.text = if (player.isPlaying()) "Pause" else "Play"
            }
            handler.postDelayed(this, 250L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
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
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 4)
        }
        val developer = TextView(this).apply {
            text = "Developed by Jeric Langco"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 34)
        }
        statusView = TextView(this).apply {
            text = "Choose a MIDI file to begin."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 18)
        }
        songView = TextView(this).apply {
            text = "No song loaded"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 12)
        }
        val openButton = Button(this).apply {
            text = "Open MIDI file"
            setOnClickListener { openMidiPicker() }
        }
        val zipButton = Button(this).apply {
            text = "Open ZIP song library"
            setOnClickListener { openZipPicker() }
        }
        val onlineButton = Button(this).apply {
            text = "Download online MIDI library"
            setOnClickListener { showOnlineLibraryDialog() }
        }
        playButton = Button(this).apply {
            text = "Play"
            isEnabled = false
            setOnClickListener { togglePlayback() }
        }
        seekBar = SeekBar(this).apply {
            max = 1000
            isEnabled = false
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                    if (fromUser) {
                        userSeeking = true
                        val duration = currentSong?.getDurationMs() ?: 0L
                        timeView?.text = "${formatTime(duration * progress / 1000L)} / ${formatTime(duration)}"
                    }
                }
                override fun onStartTrackingTouch(bar: SeekBar?) {
                    userSeeking = true
                }
                override fun onStopTrackingTouch(bar: SeekBar?) {
                    val song = currentSong
                    val player = engine
                    if (song != null && player != null) {
                        player.seekTo(song.getDurationMs() * (bar?.progress ?: 0) / 1000L)
                    }
                    userSeeking = false
                }
            })
        }
        timeView = TextView(this).apply {
            text = "00:00 / 00:00"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 18)
        }

        root.addView(title)
        root.addView(tagline)
        root.addView(developer)
        root.addView(statusView)
        root.addView(songView)
        root.addView(openButton)
        root.addView(zipButton)
        val equalizerButton = Button(this).apply {
            text = "Equalizer settings"
            setOnClickListener { showEqualizerSettings() }
        }
        root.addView(onlineButton)
        root.addView(equalizerButton)
        val effectsButton = Button(this).apply {
            text = "Audio effects settings"
            setOnClickListener { showAudioEffectsSettings() }
        }
        root.addView(effectsButton)
        val mixerButton = Button(this).apply {
            text = "MIDI channel mixer"
            setOnClickListener { showMixerSettings() }
        }
        root.addView(mixerButton)
        val vocalButton = Button(this).apply {
            text = "Vocal track settings"
            setOnClickListener { showVocalTrackSettings() }
        }
        root.addView(vocalButton)
        root.addView(playButton)
        root.addView(seekBar)
        root.addView(timeView)
        val screen = ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        }
        setContentView(screen)

        Mixer.INSTANCE.init(applicationContext)
        restoreEqualizerSettings()
        restoreAudioEffectsSettings()

        handler.post(progressUpdater)
        observeOnlineLibraryDownload()
    }


    /**
     * Initializes the recovered MidiOke v3.4.2 synthesizer with the bundled SoundFont.
     * The native engine reads the SoundFont from a filesystem path, not directly from APK assets.
     */
    private fun createSynthEngine(): SynthEngine {
        val player = SynthEngine(applicationContext)
        try {
            val directory = java.io.File(filesDir, "soundfonts")
            if (!directory.exists() && !directory.mkdirs()) {
                throw java.io.IOException("Could not create private SoundFont directory")
            }

            val soundFont = java.io.File(directory, "Classic_Karaoke.sf2")
            if (!soundFont.isFile || soundFont.length() <= 0L) {
                val temporary = java.io.File(directory, "Classic_Karaoke.sf2.part")
                assets.open("soundfonts/Classic_Karaoke.sf2").use { input ->
                    java.io.FileOutputStream(temporary).use { output ->
                        input.copyTo(output)
                        output.fd.sync()
                    }
                }
                if (soundFont.exists() && !soundFont.delete()) {
                    throw java.io.IOException("Could not replace the bundled SoundFont")
                }
                if (!temporary.renameTo(soundFont)) {
                    throw java.io.IOException("Could not install the bundled SoundFont")
                }
            }

            if (!player.loadSoundFont(soundFont.absolutePath)) {
                throw java.io.IOException("MidiOke native engine rejected Classic_Karaoke.sf2")
            }
            return player
        } catch (error: Throwable) {
            player.release()
            throw error
        }
    }

    private fun applySavedVocalSettings(player: SynthEngine) {
        val prefs = getSharedPreferences("midiflux_vocal_settings", MODE_PRIVATE)
        val path = prefs.getString("vocal_path", null)
        if (path != null && java.io.File(path).isFile) player.loadVocalTrack(path)
        player.setVocalVolume(prefs.getInt("vocal_volume", 80).coerceIn(0, 100) / 100f)
        player.setVocalOffsetMs(prefs.getInt("vocal_offset_ms", 0).coerceIn(-1000, 1000))
        player.setVocalTrim(prefs.getInt("vocal_trim_start_ms", 0).coerceAtLeast(0), prefs.getInt("vocal_trim_end_ms", 0).coerceAtLeast(0))
        player.setVocalTranspose(prefs.getInt("vocal_transpose", 0).coerceIn(-12, 12))
        if (prefs.getBoolean("vocal_enabled", false) && player.isPlaying()) player.playVocalTrack()
        else player.pauseVocalTrack()
    }

    private fun showVocalTrackSettings() {
        val prefs = getSharedPreferences("midiflux_vocal_settings", MODE_PRIVATE)
        val filePath = prefs.getString("vocal_path", null)
        val fileName = prefs.getString("vocal_name", null) ?: "No vocal file selected"
        val enabled = CheckBox(this).apply {
            text = "Mix vocal track during MIDI playback"
            isChecked = prefs.getBoolean("vocal_enabled", false)
            setTextColor(Color.WHITE)
        }
        val selectedFile = TextView(this).apply {
            text = fileName
            setTextColor(Color.rgb(91, 213, 255))
            textSize = 13f
            setPadding(0, 8, 0, 14)
        }
        val volumeLabel = TextView(this).apply { setTextColor(Color.LTGRAY); textSize = 12f }
        val volume = SeekBar(this).apply {
            max = 100
            progress = prefs.getInt("vocal_volume", 80).coerceIn(0, 100)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) { volumeLabel.text = "Vocal volume: " + value + "%" }
                override fun onStartTrackingTouch(bar: SeekBar?) {}
                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        volumeLabel.text = "Vocal volume: " + volume.progress + "%"

        val offsetLabel = TextView(this).apply { setTextColor(Color.LTGRAY); textSize = 12f }
        val offset = SeekBar(this).apply {
            max = 2000
            progress = prefs.getInt("vocal_offset_ms", 0).coerceIn(-1000, 1000) + 1000
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    val ms = value - 1000
                    offsetLabel.text = "Sync offset: " + (if (ms > 0) "+" else "") + ms + " ms"
                }
                override fun onStartTrackingTouch(bar: SeekBar?) {}
                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        offsetLabel.text = "Sync offset: " + prefs.getInt("vocal_offset_ms", 0).coerceIn(-1000, 1000) + " ms"

        val transposeLabel = TextView(this).apply { setTextColor(Color.LTGRAY); textSize = 12f }
        val transpose = SeekBar(this).apply {
            max = 24
            progress = prefs.getInt("vocal_transpose", 0).coerceIn(-12, 12) + 12
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    val semitones = value - 12
                    transposeLabel.text = "Vocal pitch: " + (if (semitones > 0) "+" else "") + semitones + " semitones"
                }
                override fun onStartTrackingTouch(bar: SeekBar?) {}
                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        transposeLabel.text = "Vocal pitch: " + prefs.getInt("vocal_transpose", 0).coerceIn(-12, 12) + " semitones"

        val trimStart = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_NUMBER
            hint = "Trim start (ms)"
            setSingleLine(true)
            setText(prefs.getInt("vocal_trim_start_ms", 0).toString())
        }
        val trimEnd = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_NUMBER
            hint = "Trim end (ms, 0 = full track)"
            setSingleLine(true)
            setText(prefs.getInt("vocal_trim_end_ms", 0).toString())
        }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 14, 28, 14)
            setBackgroundColor(Color.rgb(20, 29, 48))
            addView(enabled); addView(selectedFile); addView(volumeLabel); addView(volume)
            addView(offsetLabel); addView(offset); addView(transposeLabel); addView(transpose)
            addView(trimStart); addView(trimEnd)
        }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(content) }
        AlertDialog.Builder(this)
            .setTitle("Vocal track")
            .setView(scroll)
            .setNeutralButton("Choose audio") { _, _ -> openVocalPicker() }
            .setPositiveButton("Apply") { _, _ ->
                val startMs = trimStart.text.toString().toIntOrNull()?.coerceAtLeast(0) ?: 0
                val endMs = trimEnd.text.toString().toIntOrNull()?.coerceAtLeast(0) ?: 0
                prefs.edit().putBoolean("vocal_enabled", enabled.isChecked)
                    .putInt("vocal_volume", volume.progress)
                    .putInt("vocal_offset_ms", offset.progress - 1000)
                    .putInt("vocal_transpose", transpose.progress - 12)
                    .putInt("vocal_trim_start_ms", startMs)
                    .putInt("vocal_trim_end_ms", endMs).apply()
                engine?.let { applySavedVocalSettings(it) }
                statusView?.text = if (enabled.isChecked && filePath != null) "Vocal track settings applied"
                    else if (filePath == null) "Choose a vocal audio file to use vocal mixing" else "Vocal mixing disabled"
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun openVocalPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "audio/*"
        }
        startActivityForResult(intent, REQUEST_OPEN_VOCAL)
    }

    private fun importVocalTrack(uri: Uri) {
        statusView?.text = "Importing vocal audio…"
        worker.execute {
            try {
                var displayName = "Vocal track"
                contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                        if (index >= 0) displayName = cursor.getString(index) ?: displayName
                    }
                }
                val extension = displayName.substringAfterLast('.', "audio").lowercase()
                    .filter { it.isLetterOrDigit() }.take(8).ifBlank { "audio" }
                val directory = java.io.File(filesDir, "vocal")
                if (!directory.exists() && !directory.mkdirs()) throw java.io.IOException("Could not create vocal storage")
                val temporary = java.io.File(directory, "vocal_track.part")
                val target = java.io.File(directory, "vocal_track." + extension)
                var total = 0L
                contentResolver.openInputStream(uri)?.use { input ->
                    java.io.FileOutputStream(temporary).use { output ->
                        val buffer = ByteArray(32768)
                        while (true) {
                            val count = input.read(buffer)
                            if (count < 0) break
                            total += count
                            if (total > 512L * 1024L * 1024L) throw java.io.IOException("Vocal audio file exceeds the 512 MB limit")
                            output.write(buffer, 0, count)
                        }
                        output.fd.sync()
                    }
                } ?: throw java.io.IOException("Could not read selected audio")
                if (total <= 0L) throw java.io.IOException("Selected audio file is empty")
                if (target.exists() && !target.delete()) throw java.io.IOException("Could not replace previous vocal file")
                if (!temporary.renameTo(target)) throw java.io.IOException("Could not save vocal audio")
                getSharedPreferences("midiflux_vocal_settings", MODE_PRIVATE).edit()
                    .putString("vocal_path", target.absolutePath).putString("vocal_name", displayName).apply()
                runOnUiThread {
                    engine?.let { applySavedVocalSettings(it) }
                    statusView?.text = "Vocal audio imported: " + displayName
                }
            } catch (error: Throwable) {
                runOnUiThread { statusView?.text = "Could not import vocal audio: " + (error.message ?: error.javaClass.simpleName) }
            }
        }
    }

    private fun restoreEqualizerSettings() {
        val prefs = getSharedPreferences("midiflux_audio_settings", MODE_PRIVATE)
        val presetId = prefs.getString("eq_preset", Equalizer.DEFAULT_ID) ?: Equalizer.DEFAULT_ID
        if (presetId == Equalizer.CUSTOM) {
            for (i in 0 until Equalizer.BANDS) {
                val fallback = Equalizer.INSTANCE.getGains()[i]
                Equalizer.INSTANCE.setBand(i, prefs.getFloat("eq_band_$i", fallback))
            }
        } else {
            Equalizer.INSTANCE.selectPreset(presetId)
        }
        Equalizer.INSTANCE.setEnabled(prefs.getBoolean("eq_enabled", true))
    }

    private fun restoreAudioEffectsSettings() {
        val prefs = getSharedPreferences("midiflux_audio_effects", MODE_PRIVATE)
        Chorus.INSTANCE.configure(
            prefs.getBoolean("chorus_enabled", true),
            prefs.getInt("chorus_level_percent", (Chorus.DEFAULT_LEVEL * 100f).toInt()) / 100f
        )
        Reverb.INSTANCE.configure(
            prefs.getBoolean("reverb_enabled", true),
            prefs.getInt("reverb_level_percent", (Reverb.DEFAULT_LEVEL * 100f).toInt()) / 100f
        )
        Clarity.INSTANCE.configure(
            prefs.getBoolean("clarity_enabled", true),
            prefs.getInt("clarity_level_percent", (Clarity.DEFAULT_LEVEL * 100f).toInt()) / 100f
        )
        DynamicsProcessor.INSTANCE.setEnabled(prefs.getBoolean("dynamics_enabled", true))
        DynamicsProcessor.INSTANCE.setLevel(
            prefs.getInt("dynamics_level_percent", (DynamicsProcessor.DEFAULT_LEVEL * 100f).toInt()) / 100f
        )
        StereoBalance.INSTANCE.configure(
            prefs.getBoolean("stereo_balance_enabled", false),
            prefs.getInt("stereo_balance_value", 0).coerceIn(-100, 100) / 100f
        )
    }

    private fun showAudioEffectsSettings() {
        val prefs = getSharedPreferences("midiflux_audio_effects", MODE_PRIVATE)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 12, 28, 12)
            setBackgroundColor(Color.rgb(20, 29, 48))
        }
        val controls = LinkedHashMap<String, Pair<CheckBox, SeekBar>>()

        fun addEffect(key: String, title: String, defaultLevel: Float) {
            val enabled = CheckBox(this).apply {
                text = title
                isChecked = prefs.getBoolean("${key}_enabled", true)
                setTextColor(Color.WHITE)
                textSize = 15f
            }
            val levelLabel = TextView(this).apply {
                text = "Effect level: ${prefs.getInt("${key}_level_percent", (defaultLevel * 100f).toInt())}%"
                setTextColor(Color.LTGRAY)
                textSize = 12f
                setPadding(0, 2, 0, 0)
            }
            val slider = SeekBar(this).apply {
                max = 100
                progress = prefs.getInt("${key}_level_percent", (defaultLevel * 100f).toInt()).coerceIn(0, 100)
                setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                        levelLabel.text = "Effect level: $progress%"
                    }
                    override fun onStartTrackingTouch(bar: SeekBar?) {}
                    override fun onStopTrackingTouch(bar: SeekBar?) {}
                })
            }
            content.addView(enabled)
            content.addView(levelLabel)
            content.addView(slider)
            val divider = View(this).apply {
                setBackgroundColor(Color.rgb(62, 76, 98))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1
                ).apply { topMargin = 12; bottomMargin = 12 }
            }
            content.addView(divider)
            controls[key] = Pair(enabled, slider)
        }

        addEffect("chorus", "Chorus", Chorus.DEFAULT_LEVEL)
        addEffect("reverb", "Reverb", Reverb.DEFAULT_LEVEL)
        addEffect("clarity", "Clarity", Clarity.DEFAULT_LEVEL)
        addEffect("dynamics", "Dynamics processor", DynamicsProcessor.DEFAULT_LEVEL)

        val stereoEnabled = CheckBox(this).apply {
            text = "Enable stereo balance"
            isChecked = prefs.getBoolean("stereo_balance_enabled", false)
            setTextColor(Color.WHITE)
            textSize = 15f
        }
        val savedBalance = prefs.getInt("stereo_balance_value", 0).coerceIn(-100, 100)
        val balanceLabel = TextView(this).apply {
            text = "Balance: " + if (savedBalance < 0) "Left " + (-savedBalance) + "%" else if (savedBalance > 0) "Right " + savedBalance + "%" else "Center"
            setTextColor(Color.LTGRAY)
            textSize = 12f
        }
        val balanceSlider = SeekBar(this).apply {
            max = 200
            progress = savedBalance + 100
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                    val value = progress - 100
                    balanceLabel.text = "Balance: " + if (value < 0) "Left " + (-value) + "%" else if (value > 0) "Right " + value + "%" else "Center"
                }
                override fun onStartTrackingTouch(bar: SeekBar?) {}
                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        content.addView(stereoEnabled)
        content.addView(balanceLabel)
        content.addView(balanceSlider)

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        AlertDialog.Builder(this)
            .setTitle("Audio effects")
            .setView(scroll)
            .setPositiveButton("Apply") { _, _ ->
                fun isEffectEnabled(key: String) = controls[key]!!.first.isChecked
                fun effectLevel(key: String) = controls[key]!!.second.progress / 100f

                Chorus.INSTANCE.configure(isEffectEnabled("chorus"), effectLevel("chorus"))
                Reverb.INSTANCE.configure(isEffectEnabled("reverb"), effectLevel("reverb"))
                Clarity.INSTANCE.configure(isEffectEnabled("clarity"), effectLevel("clarity"))
                DynamicsProcessor.INSTANCE.setEnabled(isEffectEnabled("dynamics"))
                DynamicsProcessor.INSTANCE.setLevel(effectLevel("dynamics"))
                val balanceValue = balanceSlider.progress - 100
                StereoBalance.INSTANCE.configure(stereoEnabled.isChecked, balanceValue / 100f)

                val editor = prefs.edit()
                    .putBoolean("stereo_balance_enabled", stereoEnabled.isChecked)
                    .putInt("stereo_balance_value", balanceValue)
                for ((key, pair) in controls) {
                    editor.putBoolean("${key}_enabled", pair.first.isChecked)
                    editor.putInt("${key}_level_percent", pair.second.progress)
                }
                editor.apply()
                statusView?.text = "Audio effects settings applied"
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showMixerSettings() {
        val mixer = Mixer.INSTANCE
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 14, 28, 14)
            setBackgroundColor(Color.rgb(20, 29, 48))
        }
        val enhance = CheckBox(this).apply {
            text = "Automatic instrument balancing"
            isChecked = mixer.getEnhance()
            setTextColor(Color.WHITE)
        }
        content.addView(enhance)

        fun addLevel(title: String, initial: Float): SeekBar {
            val label = TextView(this).apply {
                text = "$title: " + (initial * 100f).toInt() + "%"
                setTextColor(Color.LTGRAY)
                textSize = 13f
                setPadding(0, 10, 0, 0)
            }
            val slider = SeekBar(this).apply {
                max = 150
                progress = (initial * 100f).toInt().coerceIn(0, 150)
                setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                        label.text = "$title: $progress%"
                    }
                    override fun onStartTrackingTouch(bar: SeekBar?) {}
                    override fun onStopTrackingTouch(bar: SeekBar?) {}
                })
            }
            content.addView(label)
            content.addView(slider)
            return slider
        }

        val bass = addLevel("Bass", mixer.getBass())
        val drums = addLevel("Drums", mixer.getDrums())
        val accompaniment = addLevel("Accompaniment", mixer.getAccompaniment())

        val channelHeader = TextView(this).apply {
            text = "Individual MIDI channels"
            textSize = 16f
            setTextColor(Color.rgb(91, 213, 255))
            setPadding(0, 20, 0, 6)
        }
        val channelNote = TextView(this).apply {
            text = "Adjust each channel from 0% to 150%. The melody/guide channel is protected from these level changes."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, 0, 0, 8)
        }
        content.addView(channelHeader)
        content.addView(channelNote)
        val channelSliders = ArrayList<SeekBar>(Mixer.CHANNELS)
        for (channel in 0 until Mixer.CHANNELS) {
            val guide = channel == mixer.getGuideChannel()
            val label = TextView(this).apply {
                text = mixer.channelLabel(channel) + if (guide) " · protected" else ""
                textSize = 13f
                setTextColor(Color.WHITE)
                setPadding(0, 8, 0, 0)
            }
            val valueLabel = TextView(this).apply {
                text = (mixer.channel(channel) * 100f).toInt().toString() + "%"
                textSize = 11f
                setTextColor(Color.LTGRAY)
            }
            val slider = SeekBar(this).apply {
                max = 150
                progress = (mixer.channel(channel) * 100f).toInt().coerceIn(0, 150)
                isEnabled = !guide
                setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                        valueLabel.text = "$progress%"
                    }
                    override fun onStartTrackingTouch(bar: SeekBar?) {}
                    override fun onStopTrackingTouch(bar: SeekBar?) {}
                })
            }
            content.addView(label)
            content.addView(valueLabel)
            content.addView(slider)
            channelSliders.add(slider)
        }

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        AlertDialog.Builder(this)
            .setTitle("MIDI channel mixer")
            .setView(scroll)
            .setPositiveButton("Apply") { _, _ ->
                mixer.setEnhance(enhance.isChecked)
                mixer.setBass(bass.progress / 100f)
                mixer.setDrums(drums.progress / 100f)
                mixer.setAccompaniment(accompaniment.progress / 100f)
                for (channel in 0 until Mixer.CHANNELS) {
                    if (channel != mixer.getGuideChannel()) {
                        mixer.setChannel(channel, channelSliders[channel].progress / 100f)
                    }
                }
                statusView?.text = "MIDI channel mixer settings applied"
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showEqualizerSettings() {
        val prefs = getSharedPreferences("midiflux_audio_settings", MODE_PRIVATE)
        val enabled = CheckBox(this).apply {
            text = "Enable 10-band equalizer"
            isChecked = prefs.getBoolean("eq_enabled", true)
            setTextColor(Color.WHITE)
        }
        val presets = Equalizer.INSTANCE.getPRESETS()
        val labels = presets.map { it.getLabel() } + "Custom"
        val presetIds = presets.map { it.getId() }
        val savedId = prefs.getString("eq_preset", Equalizer.DEFAULT_ID) ?: Equalizer.DEFAULT_ID
        val initialPosition = if (savedId == Equalizer.CUSTOM) presets.size
            else presetIds.indexOf(savedId).coerceAtLeast(0)
        val workingGains = FloatArray(Equalizer.BANDS) { i ->
            if (savedId == Equalizer.CUSTOM) {
                prefs.getFloat("eq_band_$i", Equalizer.INSTANCE.getGains()[i])
            } else {
                presets[initialPosition].getGains()[i]
            }
        }
        val valueLabels = ArrayList<TextView>()
        val bandSliders = ArrayList<SeekBar>()
        var updatingSliders = false

        val spinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, labels)
            setSelection(initialPosition)
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 16, 28, 8)
            setBackgroundColor(Color.rgb(20, 29, 48))
            addView(enabled)
            val presetLabel = TextView(this@MainActivity).apply {
                text = "Equalizer preset"
                setTextColor(Color.WHITE)
                textSize = 14f
                setPadding(0, 18, 0, 6)
            }
            addView(presetLabel)
            addView(spinner)
            val rangeLabel = TextView(this@MainActivity).apply {
                text = "Frequency bands  •  −12 dB to +12 dB"
                setTextColor(Color.LTGRAY)
                textSize = 12f
                setPadding(0, 18, 0, 8)
            }
            addView(rangeLabel)

            val frequencies = Equalizer.INSTANCE.getLABELS()
            for (i in 0 until Equalizer.BANDS) {
                val row = LinearLayout(this@MainActivity).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(0, 4, 0, 5)
                }
                val header = LinearLayout(this@MainActivity).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                }
                val name = TextView(this@MainActivity).apply {
                    text = "${frequencies[i]} Hz"
                    setTextColor(Color.WHITE)
                    textSize = 13f
                }
                val value = TextView(this@MainActivity).apply {
                    text = String.format("%+.1f dB", workingGains[i])
                    setTextColor(Color.rgb(91, 213, 255))
                    textSize = 12f
                    gravity = Gravity.END
                }
                header.addView(name, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
                header.addView(value)
                val slider = SeekBar(this@MainActivity).apply {
                    max = 240
                    progress = ((workingGains[i] + 12f) * 10f).toInt().coerceIn(0, 240)
                    setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                        override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                            workingGains[i] = progress / 10f - 12f
                            value.text = String.format("%+.1f dB", workingGains[i])
                            if (fromUser && !updatingSliders) spinner.setSelection(presets.size)
                        }
                        override fun onStartTrackingTouch(bar: SeekBar?) {}
                        override fun onStopTrackingTouch(bar: SeekBar?) {}
                    })
                }
                valueLabels.add(value)
                bandSliders.add(slider)
                row.addView(header)
                row.addView(slider)
                addView(row)
            }
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {}
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position >= presets.size) return
                updatingSliders = true
                val selected = presets[position].getGains()
                for (i in 0 until Equalizer.BANDS) {
                    workingGains[i] = selected[i]
                    bandSliders[i].progress = ((workingGains[i] + 12f) * 10f).toInt().coerceIn(0, 240)
                    valueLabels[i].text = String.format("%+.1f dB", workingGains[i])
                }
                updatingSliders = false
            }
        }

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        AlertDialog.Builder(this)
            .setTitle("Audio equalizer")
            .setView(scroll)
            .setPositiveButton("Apply") { _, _ ->
                val selectedPosition = spinner.selectedItemPosition.coerceIn(0, presets.size)
                val selectedId = if (selectedPosition == presets.size) Equalizer.CUSTOM else presets[selectedPosition].getId()
                if (selectedId == Equalizer.CUSTOM) {
                    for (i in 0 until Equalizer.BANDS) Equalizer.INSTANCE.setBand(i, workingGains[i])
                } else {
                    Equalizer.INSTANCE.selectPreset(selectedId)
                }
                Equalizer.INSTANCE.setEnabled(enabled.isChecked)
                val editor = prefs.edit()
                    .putBoolean("eq_enabled", enabled.isChecked)
                    .putString("eq_preset", selectedId)
                for (i in 0 until Equalizer.BANDS) editor.putFloat("eq_band_$i", workingGains[i])
                editor.apply()
                statusView?.text = if (enabled.isChecked) {
                    "Equalizer enabled: ${if (selectedId == Equalizer.CUSTOM) "Custom" else presets[selectedPosition].getLabel()}"
                } else "Equalizer disabled"
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun openMidiPicker() {
        if (loading) return
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf(
                "audio/midi", "audio/x-midi", "audio/mid", "application/octet-stream"
            ))
        }
        startActivityForResult(intent, REQUEST_OPEN_MIDI)
    }

    @Deprecated("Uses the platform document picker for compatibility with the minimum Android version")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK) return
        val uri = data?.data ?: return
        if (requestCode == REQUEST_OPEN_MIDI) loadMidi(uri)
        if (requestCode == REQUEST_OPEN_ZIP) loadZip(uri)
        if (requestCode == REQUEST_OPEN_VOCAL) importVocalTrack(uri)
    }

    private fun openZipPicker() {
        if (loading) return
        worker.execute {
            try {
                val saved = MidiZipLibrary.listStored(applicationContext)
                runOnUiThread {
                    if (saved.isEmpty()) {
                        launchZipPicker()
                    } else {
                        val labels = saved.map { "${it.getName()}  •  ${it.getSongCount()} songs" }.toMutableList()
                        labels.add("＋ Import another ZIP library")
                        AlertDialog.Builder(this)
                            .setTitle("Offline MIDI libraries")
                            .setItems(labels.toTypedArray()) { _, which ->
                                if (which == saved.size) launchZipPicker() else openSavedZip(saved[which])
                            }
                            .setNegativeButton("Close", null)
                            .show()
                    }
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    statusView?.text = "Could not read saved libraries: ${error.message ?: error.javaClass.simpleName}"
                    launchZipPicker()
                }
            }
        }
    }

    private fun launchZipPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/zip"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream"))
        }
        startActivityForResult(intent, REQUEST_OPEN_ZIP)
    }

    private fun openSavedZip(archive: MidiZipLibrary.StoredArchive) {
        loading = true
        statusView?.text = "Opening saved library…"
        worker.execute {
            try {
                val opened = MidiZipLibrary.openStored(applicationContext, archive)
                runOnUiThread {
                    zipLibrary?.close()
                    zipLibrary = opened
                    loading = false
                    statusView?.text = "Offline library ready: ${opened.getEntries().size} MIDI songs"
                    showZipSongs(opened)
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    loading = false
                    statusView?.text = "Could not open saved library: ${error.message ?: error.javaClass.simpleName}"
                }
            }
        }
    }

    private fun showZipSongs(library: MidiZipLibrary) {
        val entries = library.getEntries()
        if (entries.isEmpty()) {
            statusView?.text = "No .mid, .midi, or .kar files found in this ZIP."
            return
        }
        val labels = entries.map { "${it.getPath()}  •  ${(it.getSize() + 1023L) / 1024L} KB" }.toTypedArray()
        AlertDialog.Builder(this)
            .setTitle("Choose a MIDI song (${entries.size})")
            .setItems(labels) { _, which ->
                if (which in entries.indices) loadZipSong(library, entries[which])
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun loadZip(uri: Uri) {
        loading = true
        statusView?.text = "Importing ZIP library into offline storage…"
        worker.execute {
            try {
                val opened = MidiZipLibrary.importPersistent(applicationContext, uri)
                runOnUiThread {
                    zipLibrary?.close()
                    zipLibrary = opened
                    loading = false
                    statusView?.text = "Saved offline: ${opened.getEntries().size} MIDI songs"
                    showZipSongs(opened)
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    loading = false
                    statusView?.text = "Could not import ZIP: ${error.message ?: error.javaClass.simpleName}"
                }
            }
        }
    }

    private fun loadZipSong(library: MidiZipLibrary, entry: MidiZipLibrary.Entry) {
        if (loading) return
        loading = true
        statusView?.text = "Reading ${entry.getName()}…"
        playButton?.isEnabled = false
        worker.execute {
            try {
                val parsed = MidiParser.INSTANCE.parse(library.read(entry), true)
                val player = engine ?: createSynthEngine().also { created ->
                    created.setOnEnded { runOnUiThread { playButton?.text = "Play" } }
                    engine = created
                    applySavedVocalSettings(created)
                }
                player.loadSong(parsed)
                currentSong = parsed
                runOnUiThread {
                    loading = false
                    songView?.text = "${parsed.getTitle()}\n${parsed.getArtist()}"
                    statusView?.text = "Loaded from ZIP: ${entry.getName()}"
                    playButton?.isEnabled = true
                    playButton?.text = "Play"
                    seekBar?.isEnabled = true
                    seekBar?.progress = 0
                    timeView?.text = "00:00 / ${formatTime(parsed.getDurationMs())}"
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    loading = false
                    statusView?.text = "Could not load ZIP song: ${error.message ?: error.javaClass.simpleName}"
                }
            }
        }
    }
    private fun loadMidi(uri: Uri) {
        loading = true
        statusView?.text = "Reading and analyzing MIDI file…"
        playButton?.isEnabled = false
        worker.execute {
            try {
                val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    ?: throw IllegalStateException("Could not open the selected file")
                val parsed = MidiParser.INSTANCE.parse(bytes, true)
                val player = engine ?: createSynthEngine().also { created ->
                    created.setOnEnded {
                        runOnUiThread { playButton?.text = "Play" }
                    }
                    engine = created
                    applySavedVocalSettings(created)
                }
                player.loadSong(parsed)
                currentSong = parsed
                runOnUiThread {
                    loading = false
                    songView?.text = "${parsed.getTitle()}\n${parsed.getArtist()}"
                    statusView?.text = "MIDI loaded successfully"
                    playButton?.isEnabled = true
                    playButton?.text = "Play"
                    seekBar?.isEnabled = true
                    seekBar?.progress = 0
                    timeView?.text = "00:00 / ${formatTime(parsed.getDurationMs())}"
                }
            } catch (error: Throwable) {
                runOnUiThread {
                    loading = false
                    statusView?.text = "Could not load MIDI: ${error.message ?: error.javaClass.simpleName}"
                }
            }
        }
    }

    private fun togglePlayback() {
        val player = engine ?: return
        try {
            if (player.isPlaying()) {
                player.pause()
                player.pauseVocalTrack()
                playButton?.text = "Play"
            } else {
                player.play()
                val vocalPrefs = getSharedPreferences("midiflux_vocal_settings", MODE_PRIVATE)
                if (vocalPrefs.getBoolean("vocal_enabled", false) &&
                    vocalPrefs.getString("vocal_path", null) != null) player.playVocalTrack()
                playButton?.text = "Pause"
                statusView?.text = "Playing"
            }
        } catch (error: Throwable) {
            statusView?.text = "Playback error: ${error.message ?: error.javaClass.simpleName}"
        }
    }

    private fun showOnlineLibraryDialog() {
        val savedUrl = getSharedPreferences("midiflux_settings", MODE_PRIVATE)
            .getString("library_manifest_url", "https://71svolctb0k2nwdn.public.blob.vercel-storage.com/manifest.json") ?: "https://71svolctb0k2nwdn.public.blob.vercel-storage.com/manifest.json"
        val field = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI
            hint = "https://…/manifest.json"
            setSingleLine(true)
            setText(savedUrl)
            setSelection(text.length)
        }
        AlertDialog.Builder(this)
            .setTitle("Online MIDI library")
            .setMessage("Enter the public HTTPS manifest URL for your MidiFlux library.")
            .setView(field)
            .setPositiveButton("Download") { _, _ ->
                val address = field.text.toString().trim()
                if (!address.startsWith("https://")) {
                    statusView?.text = "Please enter a valid HTTPS manifest URL."
                } else {
                    getSharedPreferences("midiflux_settings", MODE_PRIVATE)
                        .edit().putString("library_manifest_url", address).apply()
                    startOnlineLibraryDownload(address)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun startOnlineLibraryDownload(address: String) {
        val input = Data.Builder()
            .putString(MidiLibraryDownloadWorker.KEY_MANIFEST_URL, address)
            .build()
        val request = OneTimeWorkRequestBuilder<MidiLibraryDownloadWorker>()
            .setInputData(input)
            .build()
        WorkManager.getInstance(applicationContext).enqueueUniqueWork(
            "midiflux-online-library",
            ExistingWorkPolicy.REPLACE,
            request
        )
        statusView?.text = "Starting online MIDI library download…"
    }

    private fun observeOnlineLibraryDownload() {
        WorkManager.getInstance(applicationContext)
            .getWorkInfosForUniqueWorkLiveData("midiflux-online-library")
            .observe(this) { infos ->
                val info = infos?.firstOrNull() ?: return@observe
                val progress = info.progress.getInt(MidiLibraryDownloadWorker.KEY_PROGRESS, 0)
                val message = info.progress.getString(MidiLibraryDownloadWorker.KEY_STATUS)
                when (info.state) {
                    WorkInfo.State.ENQUEUED, WorkInfo.State.RUNNING, WorkInfo.State.BLOCKED -> {
                        statusView?.text = if (info.state == WorkInfo.State.RUNNING) {
                            "${message ?: "Downloading MIDI library"} • $progress%"
                        } else "Online library download queued…"
                    }
                    WorkInfo.State.SUCCEEDED -> {
                        statusView?.text = "Online library downloaded, verified, and saved offline."
                    }
                    WorkInfo.State.FAILED -> {
                        statusView?.text = info.outputData.getString(MidiLibraryDownloadWorker.KEY_STATUS)
                            ?: "Online library download failed. Existing offline library was kept."
                    }
                    WorkInfo.State.CANCELLED -> statusView?.text = "Online library download cancelled."
                }
            }
    }

    private fun formatTime(milliseconds: Long): String {
        val seconds = (milliseconds.coerceAtLeast(0L) / 1000L)
        return String.format("%02d:%02d", seconds / 60L, seconds % 60L)
    }

    override fun onDestroy() {
        handler.removeCallbacks(progressUpdater)
        engine?.release()
        zipLibrary?.close()
        zipLibrary = null
        engine = null
        worker.shutdownNow()
        super.onDestroy()
    }

    private companion object {
        const val REQUEST_OPEN_MIDI = 7104
        const val REQUEST_OPEN_ZIP = 7105
        const val REQUEST_OPEN_VOCAL = 7106
    }
}
