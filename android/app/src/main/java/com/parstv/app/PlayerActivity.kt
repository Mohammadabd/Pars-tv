package com.parstv.app

import android.os.Bundle
import android.view.KeyEvent
import androidx.fragment.app.FragmentActivity
import androidx.media3.ui.PlayerView

/**
 * Full-screen live playback.
 * - Uses LivePlayer: a dropped stream auto-reconnects up to 3 times, then
 *   reports the channel dead so the catalog can be marked (signal issue).
 * - Channel up/down keys surf within the same group.
 */
class PlayerActivity : FragmentActivity() {
    private lateinit var livePlayer: LivePlayer
    private var groupChannels: List<Channel> = emptyList()
    private var index: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = PlayerView(this)
        setContentView(view)
        livePlayer = LivePlayer(this) { /* dead channel: TODO mark + offer next */ }
        view.player = livePlayer.exo
        val url = intent.getStringExtra(EXTRA_URL).orEmpty()
        if (url.isNotEmpty()) livePlayer.play(url)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        when (keyCode) {
            KeyEvent.KEYCODE_CHANNEL_UP, KeyEvent.KEYCODE_DPAD_UP -> surf(+1)
            KeyEvent.KEYCODE_CHANNEL_DOWN, KeyEvent.KEYCODE_DPAD_DOWN -> surf(-1)
            else -> return super.onKeyDown(keyCode, event)
        }
        return true
    }

    private fun surf(delta: Int) {
        if (groupChannels.isEmpty()) return
        index = (index + delta + groupChannels.size) % groupChannels.size
        livePlayer.play(groupChannels[index].streamUrl)
    }

    override fun onDestroy() {
        livePlayer.exo.release()
        super.onDestroy()
    }

    companion object {
        const val EXTRA_URL = "url"
        const val EXTRA_NAME = "name"
        const val EXTRA_GROUP = "group"
    }
}
