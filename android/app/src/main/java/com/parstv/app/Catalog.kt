package com.parstv.app

import org.json.JSONObject
import java.net.URL

/** Shared Pars TV catalog, served by the single backend (backend/catalog.json). */
data class Channel(
    val name: String,
    val group: String,
    val category: String,
    val streamUrl: String,
    val logoUrl: String?
)

data class Title(
    val name: String,
    val section: String,
    val year: Int?,
    val streamUrl: String
)

object Catalog {
    // Point this at the hosted backend catalog (same file every client reads).
    const val CATALOG_URL = "https://raw.githubusercontent.com/Mohammadabd/Pars-tv/main/backend/catalog.json"

    fun load(): Pair<List<Channel>, List<Title>> {
        val root = JSONObject(URL(CATALOG_URL).readText())
        val channels = mutableListOf<Channel>()
        val chArr = root.getJSONArray("channels")
        for (i in 0 until chArr.length()) {
            val c = chArr.getJSONObject(i)
            channels += Channel(
                name = c.optString("name"),
                group = c.optString("group"),
                category = c.optString("category"),
                streamUrl = c.optString("stream"),
                logoUrl = c.optString("logo").ifEmpty { null }
            )
        }
        val titles = mutableListOf<Title>()
        val itemArr = root.getJSONArray("items")
        for (i in 0 until itemArr.length()) {
            val t = itemArr.getJSONObject(i)
            titles += Title(
                name = t.optString("title"),
                section = t.optString("section"),
                year = if (t.has("year")) t.optInt("year") else null,
                streamUrl = t.optString("stream")
            )
        }
        return channels to titles
    }
}
