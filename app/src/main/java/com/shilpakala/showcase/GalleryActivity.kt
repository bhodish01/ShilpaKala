package com.shilpakala.showcase

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val rvGallery = findViewById<RecyclerView>(R.id.rvGallery)
        rvGallery.layoutManager = GridLayoutManager(this, 2)
        rvGallery.setHasFixedSize(true)
        rvGallery.setItemViewCacheSize(20)
        rvGallery.adapter = SculptureAdapter(SculptureData.sculptures) { sculpture ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("sculpture_id", sculpture.id)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnBack).setOnClickListener { finish() }
        setupBottomNav()
    }

    private fun setupBottomNav() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        findViewById<LinearLayout>(R.id.navArtists).setOnClickListener {
            startActivity(Intent(this, ArtistActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navGallery).setOnClickListener { /* already here */ }
        findViewById<LinearLayout>(R.id.navHeritage).setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }
    }
}