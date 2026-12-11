package com.appai.qazaqtrip

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appai.qazaqtrip.databinding.FragmentFavoritesBinding

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var placeAdapter: PlaceAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFavoritesBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        placeAdapter = PlaceAdapter(emptyList()) { place ->
            openDetail(place)
        }

        binding.favoritesRecyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        binding.favoritesRecyclerView.adapter = placeAdapter

        loadFavorites()
    }

    override fun onResume() {
        super.onResume()

        if (_binding != null && ::placeAdapter.isInitialized) {
            loadFavorites()
        }
    }

    private fun loadFavorites() {

        val preferences = requireContext()
            .getSharedPreferences(
                "favorites",
                Context.MODE_PRIVATE
            )

        val favorites = PlaceRepository.places.filter { place ->
            preferences.getBoolean("place_${place.id}", false)
        }

        placeAdapter.updateList(favorites)

        binding.emptyText.visibility =
            if (favorites.isEmpty()) View.VISIBLE else View.GONE

        binding.favoritesRecyclerView.visibility =
            if (favorites.isEmpty()) View.GONE else View.VISIBLE
    }

    private fun openDetail(place: Place) {

        val intent = Intent(
            requireContext(),
            DetailActivity::class.java
        )

        intent.putExtra("id", place.id)
        intent.putExtra("name", place.name)
        intent.putExtra("region", place.region)
        intent.putExtra("category", place.category)
        intent.putExtra("description", place.description)
        intent.putExtra("image", place.image)
        intent.putExtra("price", place.price)

        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
