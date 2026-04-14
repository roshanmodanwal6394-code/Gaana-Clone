package com.example.gaanaclone

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PlayerActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private var audioResId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        val txtSongTitle = findViewById<TextView>(R.id.txtSongTitle)
        val txtSongArtist = findViewById<TextView>(R.id.txtSongArtist)
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnPause = findViewById<Button>(R.id.btnPause)
        val btnStop = findViewById<Button>(R.id.btnStop)

        val songTitle = intent.getStringExtra("songTitle") ?: "Unknown Song"
        val songArtist = intent.getStringExtra("songArtist") ?: "Unknown Artist"
        audioResId = intent.getIntExtra("audioResId", 0)

        txtSongTitle.text = songTitle
        txtSongArtist.text = songArtist

        if (audioResId != 0) {
            mediaPlayer = MediaPlayer.create(this, audioResId)
        }

        btnPlay.setOnClickListener {
            if (mediaPlayer != null) {
                mediaPlayer?.start()
            } else {
                Toast.makeText(this, "Song not found", Toast.LENGTH_SHORT).show()
            }
        }

        btnPause.setOnClickListener {
            if (mediaPlayer != null && mediaPlayer!!.isPlaying) {
                mediaPlayer?.pause()
            }
        }

        btnStop.setOnClickListener {
            if (mediaPlayer != null) {
                if (mediaPlayer!!.isPlaying) {
                    mediaPlayer?.stop()
                    mediaPlayer?.release()
                    mediaPlayer = MediaPlayer.create(this, audioResId)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}