package com.parstv.app

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer

/**
 * Live player with self-healing playback:
 * competitor reviews (Rubico on Roku, GLWiz) show the #1 complaint is a
 * stream dropping and forcing the user to restart the app. Here a failed
 * live stream reloads itself up to MAX_RETRIES times, then reports the
 * channel dead so the UI can offer the next channel in the group.
 */
class LivePlayer(context: Context, private val onDeadChannel: (String) -> Unit) {
    val exo: ExoPlayer = ExoPlayer.Builder(context).build()
    private var retries = 0
    private var currentUrl: String = ""

    init {
        exo.addListener(object : Player.Listener {
            override fun onPlayerError(error: PlaybackException) {
                if (retries < MAX_RETRIES) {
                    retries++
                    exo.setMediaItem(MediaItem.fromUri(currentUrl))
                    exo.prepare()
                    exo.play()
                } else {
                    onDeadChannel(currentUrl)
                }
            }
            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_READY) retries = 0
            }
        })
    }

    fun play(url: String) {
        currentUrl = url
        retries = 0
        exo.setMediaItem(MediaItem.fromUri(url))
        exo.prepare()
        exo.play()
    }

    companion object { const val MAX_RETRIES = 3 }
}
