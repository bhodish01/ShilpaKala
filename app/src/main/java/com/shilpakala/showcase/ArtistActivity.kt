package com.shilpakala.showcase

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class ArtistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_artist)

        val rvWorks = findViewById<RecyclerView>(R.id.rvArtistWorks)
        rvWorks.layoutManager = GridLayoutManager(this, 2)
        rvWorks.adapter = SculptureAdapter(SculptureData.sculptures) { sculpture ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("sculpture_id", sculpture.id)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<MaterialButton>(R.id.btnViewPortfolio).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        setupBottomNav()
    }

    private fun setupBottomNav() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        findViewById<LinearLayout>(R.id.navArtists).setOnClickListener { }
        findViewById<LinearLayout>(R.id.navGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navHeritage).setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }
    }
}