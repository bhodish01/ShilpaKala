package com.shilpakala.showcase

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class HeritageActivity : AppCompatActivity() {

    // Tracks which WIP step was tapped for upload
    private var selectedStepIndex = -1

    // The 4 WIP ImageViews
    private lateinit var wipImages: List<ImageView>

    // Image picker launcher
    private val pickImage = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri: Uri? = result.data?.data
            if (uri != null && selectedStepIndex >= 0) {
                // Load picked image into the correct WIP step
                Glide.with(this)
                    .load(uri)
                    .centerCrop()
                    .into(wipImages[selectedStepIndex])
                Toast.makeText(this, "Photo updated!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_heritage)

        // Back button
        findViewById<LinearLayout>(R.id.btnBack).setOnClickListener { finish() }

        // Collect all 4 WIP image views
        wipImages = listOf(
            findViewById(R.id.ivWip1),
            findViewById(R.id.ivWip2),
            findViewById(R.id.ivWip3),
            findViewById(R.id.ivWip4)
        )

        // Load default images using Glide (smooth + memory efficient)
        val defaultImages = listOf(
            R.drawable.sculpture_04,
            R.drawable.sculpture_05,
            R.drawable.sculpture_06,
            R.drawable.sculpture_01
        )
        wipImages.forEachIndexed { index, imageView ->
            Glide.with(this)
                .load(defaultImages[index])
                .centerCrop()
                .placeholder(android.R.color.darker_gray)
                .into(imageView)
        }

        // Tap any WIP image to replace it with a photo from gallery
        val uploadButtons = listOf(
            R.id.btnUploadWip1,
            R.id.btnUploadWip2,
            R.id.btnUploadWip3,
            R.id.btnUploadWip4
        )
        uploadButtons.forEachIndexed { index, btnId ->
            findViewById<LinearLayout>(btnId).setOnClickListener {
                selectedStepIndex = index
                openImagePicker()
            }
        }

        setupBottomNav()
    }

    private fun openImagePicker() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        intent.type = "image/*"
        pickImage.launch(intent)
    }

    private fun setupBottomNav() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        findViewById<LinearLayout>(R.id.navArtists).setOnClickListener {
            startActivity(Intent(this, ArtistActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navHeritage).setOnClickListener { }
    }
}