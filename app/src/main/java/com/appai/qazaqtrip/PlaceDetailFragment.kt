package com.appai.qazaqtrip

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.appai.qazaqtrip.databinding.FragmentPlaceDetailBinding
import com.google.android.material.snackbar.Snackbar
import java.text.NumberFormat
import java.util.Locale

class PlaceDetailFragment :
    Fragment(R.layout.fragment_place_detail) {

    private var _binding: FragmentPlaceDetailBinding? = null

    private val binding get() = _binding!!

    private var place: Place? = null

    companion object {

        private const val ARG_PLACE_ID = "place_id"

        fun newInstance(placeId: Int): PlaceDetailFragment {

            val fragment = PlaceDetailFragment()

            fragment.arguments = Bundle().apply {

                putInt(ARG_PLACE_ID, placeId)
            }

            return fragment
        }
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentPlaceDetailBinding.bind(view)

        val placeId = arguments
            ?.getInt(ARG_PLACE_ID, -1) ?: -1

        place = PlaceRepository.places.find {

            it.id == placeId
        }

        val selectedPlace = place ?: return

        showPlace(selectedPlace)

        setupButtons(selectedPlace)

        updateFavoriteButton()
    }

    private fun showPlace(place: Place) {

        binding.btnCreateTrip.setOnClickListener {

            val placeName = binding.detailName.text.toString()

            val tripIntent = Intent(
                requireContext(),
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

        binding.detailImage.setImageResource(
            place.image
        )

        binding.detailImage.contentDescription =
            place.name

        binding.detailName.text = place.name

        binding.detailRegion.text = place.region

        binding.detailCategory.text = place.category

        binding.detailDescription.text =
            place.description

        val formattedPrice = NumberFormat
            .getIntegerInstance(Locale("ru", "RU"))
            .format(place.price)

        binding.detailPrice.text =
            "$formattedPrice ₸"
    }

    private fun setupButtons(place: Place) {

        binding.btnMap.setOnClickListener {

            openMap(place)
        }

        binding.btnFavorite.setOnClickListener {

            toggleFavorite(place)
        }

        binding.btnShare.setOnClickListener {

            sharePlace(place)
        }
    }

    private fun openMap(place: Place) {

        val query = Uri.encode(
            "${place.name}, ${place.region}, Қазақстан"
        )

        val mapIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("geo:0,0?q=$query")
        )

        try {

            startActivity(mapIntent)

        } catch (e: ActivityNotFoundException) {

            val browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(
                    "https://www.google.com/maps/search/?api=1&query=$query"
                )
            )

            try {

                startActivity(browserIntent)

            } catch (e: ActivityNotFoundException) {

                showMessage("Карта қолданбасы табылмады")
            }
        }
    }

    private fun toggleFavorite(place: Place) {

        val preferences = requireContext()
            .getSharedPreferences(
                "favorites",
                Context.MODE_PRIVATE
            )

        val key = "place_${place.id}"

        val isFavorite = preferences.getBoolean(
            key,
            false
        )

        preferences.edit()
            .putBoolean(key, !isFavorite)
            .apply()

        updateFavoriteButton()

        if (isFavorite) {

            showMessage("Таңдаулыдан өшірілді")

        } else {

            showMessage("Таңдаулыға қосылды")
        }
    }

    private fun updateFavoriteButton() {

        val selectedPlace = place ?: return

        val preferences = requireContext()
            .getSharedPreferences(
                "favorites",
                Context.MODE_PRIVATE
            )

        val isFavorite = preferences.getBoolean(
            "place_${selectedPlace.id}",
            false
        )

        _binding?.btnFavorite?.text =
            if (isFavorite) {

                "Таңдаулыдан өшіру"

            } else {

                "Таңдаулыға қосу"
            }
    }

    private fun sharePlace(place: Place) {

        val message = """
            QazaqTrip

            ${place.name}
            ${place.region}

            ${place.description}

            Шамамен бағасы: ${place.price} ₸
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {

            type = "text/plain"

            putExtra(Intent.EXTRA_TEXT, message)
        }

        startActivity(
            Intent.createChooser(
                intent,
                "Орынмен бөлісу"
            )
        )
    }

    private fun showMessage(message: String) {

        _binding?.root?.let {

            Snackbar.make(
                it,
                message,
                Snackbar.LENGTH_SHORT
            ).show()
        }
    }

    override fun onResume() {
        super.onResume()

        updateFavoriteButton()
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}