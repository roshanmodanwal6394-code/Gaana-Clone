package com.example.gaanaclone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPunjabi = findViewById<Button>(R.id.btnPunjabi)
        val btnBollywood = findViewById<Button>(R.id.btnBollywood)

        btnPunjabi.setOnClickListener {
            val intent = Intent(this, SongListActivity::class.java)
            intent.putExtra("category", "Punjabi")
            startActivity(intent)
        }

        btnBollywood.setOnClickListener {
            val intent = Intent(this, SongListActivity::class.java)
            intent.putExtra("category", "Bollywood")
            startActivity(intent)
        }
    }
}