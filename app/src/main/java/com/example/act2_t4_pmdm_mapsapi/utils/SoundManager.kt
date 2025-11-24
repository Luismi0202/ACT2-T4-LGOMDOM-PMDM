package com.example.act2_t4_pmdm_mapsapi.utils

import android.content.Context
import android.media.MediaPlayer

class SoundManager(private val context: Context) {
    private var cashRegisterPlayer: MediaPlayer? = null
    private var explosionPlayer: MediaPlayer? = null

    fun playCashRegisterSound() {
        try {
            // Usando sonidos del sistema Android
            val ringtoneUri = android.media.RingtoneManager.getDefaultUri(
                android.media.RingtoneManager.TYPE_NOTIFICATION
            )

            val player = MediaPlayer.create(context, ringtoneUri)
            player?.setOnCompletionListener {
                it.release()
            }
            player?.start()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playExplosionSound() {
        try {
            // Usando un sonido diferente del sistema
            val ringtoneUri = android.media.RingtoneManager.getDefaultUri(
                android.media.RingtoneManager.TYPE_ALARM
            )

            val player = MediaPlayer.create(context, ringtoneUri)
            player?.setOnCompletionListener {
                it.release()
            }
            player?.start()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun release() {
        cashRegisterPlayer?.release()
        explosionPlayer?.release()
        cashRegisterPlayer = null
        explosionPlayer = null
    }
}

