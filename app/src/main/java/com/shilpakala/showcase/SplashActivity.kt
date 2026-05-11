package com.shilpakala.showcase

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<TextView>(R.id.tvSplashTitle)
        val tagline = findViewById<TextView>(R.id.tvSplashTagline)
        val btnExplore = findViewById<MaterialButton>(R.id.btnExploreGallery)
        val btnLearn = findViewById<TextView>(R.id.btnLearnMore)

        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        fadeIn.duration = 1200
        logo.startAnimation(fadeIn)
        tagline.startAnimation(fadeIn)

        btnExplore.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        btnLearn.setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }
    }
}