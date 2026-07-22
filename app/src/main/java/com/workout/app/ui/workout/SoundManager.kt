package com.workout.app.ui.workout

import android.media.AudioManager
import android.media.ToneGenerator

class SoundManager {

    private val toneGen: ToneGenerator? = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, 90)
    } catch (e: Exception) { null }

    fun playCountdownTick() = toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP, 80)
    fun playGo()            = toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP, 250)
    fun playRelax()         = toneGen?.startTone(ToneGenerator.TONE_PROP_ACK, 220)
    fun playRest()          = toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP2, 350)
    fun playFinish()        = toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP2, 700)
    fun playStop()          = toneGen?.startTone(ToneGenerator.TONE_PROP_NACK, 250)

    fun release() = toneGen?.release()
}
