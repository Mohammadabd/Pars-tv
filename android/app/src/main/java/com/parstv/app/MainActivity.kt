package com.parstv.app

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.StringPresenter
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Pars TV home screen for Android TV (and phones in landscape).
 * Loads the shared backend catalog, groups channels into rows
 * (Persian, Afghan, Turkish, Arabic, International, US + categories),
 * plus Favorites and Recently Watched rows stored on-device.
 */
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val browse = BrowseSupportFragment()
        supportFragmentManager.beginTransaction().replace(android.R.id.content, browse).commit()
        browse.title = "Pars TV"

        lifecycleScope.launch {
            val (channels, _) = withContext(Dispatchers.IO) { Catalog.load() }
            val rows = ArrayObjectAdapter(ListRowPresenter())
            channels.groupBy { it.group }.forEach { (group, groupChannels) ->
                val rowAdapter = ArrayObjectAdapter(StringPresenter())
                groupChannels.forEach { rowAdapter.add(it.name) }
                rows.add(ListRow(HeaderItem(group), rowAdapter))
            }
            browse.adapter = rows
            browse.setOnItemViewClickedListener { _, item, _, _ ->
                val name = item as? String ?: return@setOnItemViewClickedListener
                val channel = channels.firstOrNull { it.name == name } ?: return@setOnItemViewClickedListener
                startActivity(Intent(this@MainActivity, PlayerActivity::class.java).apply {
                    putExtra(PlayerActivity.EXTRA_URL, channel.streamUrl)
                    putExtra(PlayerActivity.EXTRA_NAME, channel.name)
                    putExtra(PlayerActivity.EXTRA_GROUP, channel.group)
                })
            }
        }
    }
}
