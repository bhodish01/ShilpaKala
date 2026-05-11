package com.shilpakala.showcase

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Featured Collection RecyclerView (horizontal)
        val rvFeatured = findViewById<RecyclerView>(R.id.rvFeaturedCollection)
        rvFeatured.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvFeatured.adapter = SculptureAdapter(SculptureData.sculptures.take(5), true) { sculpture ->
            openDetail(sculpture)
        }

        // Top Artists click
        val artistCard = findViewById<LinearLayout>(R.id.cardArtist)
        artistCard.setOnClickListener {
            startActivity(Intent(this, ArtistActivity::class.java))
        }

        // View All Gallery
        val btnViewAll = findViewById<TextView>(R.id.tvViewAllGallery)
        btnViewAll.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        // Heritage button
        val btnHeritage = findViewById<LinearLayout>(R.id.btnHeritage)
        btnHeritage.setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }

        // Bottom navigation
        setupBottomNav()
    }

    private fun openDetail(sculpture: Sculpture) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("sculpture_id", sculpture.id)
        startActivity(intent)
    }

    private fun setupBottomNav() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener { /* already home */ }
        findViewById<LinearLayout>(R.id.navArtists).setOnClickListener {
            startActivity(Intent(this, ArtistActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navHeritage).setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }
    }
}