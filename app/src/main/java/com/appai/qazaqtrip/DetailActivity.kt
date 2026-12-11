package com.appai.qazaqtrip

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appai.qazaqtrip.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar
import java.util.Locale

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    private var placeId = 0
    private var placeName = ""
    private var placeRegion = ""
    private var placeDescription = ""
    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { view, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )

            insets
        }

        loadPlace()
        setupButtons()
    }

    // Туристік орынның мәліметтерін жүктеу

    private fun loadPlace() {

        placeId = intent.getIntExtra("id", 0)

        placeName =
            intent.getStringExtra("name") ?: ""

        placeRegion =
            intent.getStringExtra("region") ?: ""

        placeDescription =
            intent.getStringExtra("description") ?: ""

        val category =
            intent.getStringExtra("category") ?: ""

        val image =
            intent.getIntExtra("image", R.drawable.kolsai)

        val price =
            intent.getIntExtra("price", 0)

        binding.detailName.text = placeName
        binding.detailRegion.text = placeRegion
        binding.detailCategory.text = category
        binding.detailDescription.text = placeDescription

        binding.detailImage.setImageResource(image)

        binding.detailPrice.text = String.format(
            Locale.US,
            "%,d ₸ бастап",
            price
        ).replace(',', ' ')

        val preferences = getSharedPreferences(
            "favorites",
            MODE_PRIVATE
        )

        isFavorite = preferences.getBoolean(
            "place_$placeId",
            false
        )

        updateFavoriteButton()
    }

    // Барлық батырмалардың әрекеттері

    private fun setupButtons() {

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnCreateTrip.setOnClickListener {
            createTrip()
        }

        binding.btnMap.setOnClickListener {
            openMap()
        }

        binding.btnShare.setOnClickListener {
            sharePlace()
        }

        binding.btnFavorite.setOnClickListener {
            toggleFavorite()
        }
    }

    // Туристік орыннан саяхат құру

    private fun createTrip() {

        val tripIntent = Intent(
            this,
            CreateTripActivity::class.java
        )

        tripIntent.putExtra(
            "prefill_title",
            "$placeName — саяхат"
        )

        tripIntent.putExtra(
            "prefill_destination",
            placeName
        )

        startActivity(tripIntent)
    }

    // Картадан туристік орынды ашу

    private fun openMap() {

        val query = Uri.encode(
            "$placeName, $placeRegion, Қазақстан"
        )

        val uri = Uri.parse(
            "geo:0,0?q=$query"
        )

        val mapIntent = Intent(
            Intent.ACTION_VIEW,
            uri
        )

        try {

            startActivity(mapIntent)

        } catch (e: ActivityNotFoundException) {

            val browserUri = Uri.parse(
                "https://www.google.com/maps/search/?api=1&query=$query"
            )

            try {

                startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        browserUri
                    )
                )

            } catch (e: ActivityNotFoundException) {

                Snackbar.make(
                    binding.root,
                    "Карта немесе браузер табылмады",
                    Snackbar.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Туристік орынмен бөлісу

    private fun sharePlace() {

        val message = """
            $placeName
            $placeRegion

            $placeDescription

            QazaqTrip — Қазақстанды бірге ашайық!
        """.trimIndent()

        val shareIntent = Intent(
            Intent.ACTION_SEND
        )

        shareIntent.type = "text/plain"

        shareIntent.putExtra(
            Intent.EXTRA_TEXT,
            message
        )

        startActivity(
            Intent.createChooser(
                shareIntent,
                "Достармен бөлісу"
            )
        )
    }

    // Таңдаулыға қосу немесе өшіру

    private fun toggleFavorite() {

        isFavorite = !isFavorite

        val preferences = getSharedPreferences(
            "favorites",
            MODE_PRIVATE
        )

        preferences.edit()
            .putBoolean("place_$placeId", isFavorite)
            .apply()

        updateFavoriteButton()

        val message = if (isFavorite) {
            "Таңдаулыға қосылды"
        } else {
            "Таңдаулыдан өшірілді"
        }

        Snackbar.make(
            binding.root,
            message,
            Snackbar.LENGTH_SHORT
        ).show()
    }

    // Таңдаулы батырмасының мәтінін жаңарту

    private fun updateFavoriteButton() {

        binding.btnFavorite.text = if (isFavorite) {
            "Таңдаулыда"
        } else {
            "Таңдаулыға қосу"
        }
    }
}