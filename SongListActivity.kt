package com.example.gaanaclone

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SongListActivity : AppCompatActivity() {

    private lateinit var txtCategoryTitle: TextView
    private lateinit var listViewSongs: ListView
    private lateinit var songObjects: ArrayList<Song>
    private lateinit var songTitles: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_song_list)

        txtCategoryTitle = findViewById(R.id.txtCategoryTitle)
        listViewSongs = findViewById(R.id.listViewSongs)

        val category = intent.getStringExtra("category") ?: "Songs"
        txtCategoryTitle.text = "$category Songs"

        // Removed extra songs to reduce app size
        songObjects = when (category) {
            "Punjabi" -> arrayListOf(
                Song("Punjabi Song 1", "Punjabi Singer", R.raw.punjabi1)
            )

            "Bollywood" -> arrayListOf(
                Song("Bollywood Song 1", "Bollywood Singer", R.raw.bollywood1)
            )

            else -> arrayListOf()
        }

        songTitles = ArrayList()
        for (song in songObjects) {
            songTitles.add("${song.title} - ${song.artist}")
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, songTitles)
        listViewSongs.adapter = adapter

        listViewSongs.setOnItemClickListener { _, _, position, _ ->
            val selectedSong = songObjects[position]

            val intent = Intent(this, PlayerActivity::class.java)
            intent.putExtra("songTitle", selectedSong.title)
            intent.putExtra("songArtist", selectedSong.artist)
            intent.putExtra("audioResId", selectedSong.audioResId)
            startActivity(intent)
        }
    }
}