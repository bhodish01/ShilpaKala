package com.shilpakala.showcase

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.github.chrisbanes.photoview.PhotoView
import com.google.android.material.button.MaterialButton

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val sculptureId = intent.getStringExtra("sculpture_id") ?: return
        val sculpture = SculptureData.sculptures.find { it.id == sculptureId } ?: return

        // Load image with zoom
        val photoView = findViewById<PhotoView>(R.id.photoView)
        Glide.with(this).load(sculpture.imageRes).into(photoView)

        // Set text fields
        findViewById<TextView>(R.id.tvDetailName).text = sculpture.name
        findViewById<TextView>(R.id.tvDetailId).text = "ID: ${sculpture.id}"
        findViewById<TextView>(R.id.tvDetailPrice).text = sculpture.price
        findViewById<TextView>(R.id.tvDetailDescription).text = sculpture.description
        findViewById<TextView>(R.id.tvDetailMaterial).text = sculpture.material
        findViewById<TextView>(R.id.tvDetailHeight).text = sculpture.height
        findViewById<TextView>(R.id.tvDetailWeight).text = sculpture.weight

        // Back button
        findViewById<LinearLayout>(R.id.btnBack).setOnClickListener { finish() }

        // WhatsApp Enquiry Button — includes product ID
        findViewById<MaterialButton>(R.id.btnEnquire).setOnClickListener {
            openWhatsApp(sculpture)
        }

        // Work in Progress button
        findViewById<LinearLayout>(R.id.btnWorkInProgress).setOnClickListener {
            val intent = Intent(this, HeritageActivity::class.java)
            intent.putExtra("show_wip", true)
            startActivity(intent)
        }
    }

    private fun openWhatsApp(sculpture: Sculpture) {
        val message = "Namaste! I am interested in your sculpture.\n\n" +
                "📿 *Product Name:* ${sculpture.name}\n" +
                "🆔 *Product ID:* ${sculpture.id}\n" +
                "💰 *Listed Price:* ${sculpture.price}\n" +
                "📐 *Size:* ${sculpture.height} | ${sculpture.weight}\n\n" +
                "Please share more details, photos, and final pricing. Thank you!"

        val encodedMessage = Uri.encode(message)
        // Replace with actual Shilpi's WhatsApp number (91 + number, no spaces/dashes)
        val phoneNumber = "919742424789"

        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://wa.me/$phoneNumber?text=$encodedMessage")
            }
            startActivity(intent)
        } catch (e: Exception) {
            // If WhatsApp not installed, open in browser
            val browserIntent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/$phoneNumber?text=$encodedMessage"))
            startActivity(browserIntent)
        }
    }
}