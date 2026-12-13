package com.appai.qazaqtrip

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appai.qazaqtrip.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    private lateinit var placeAdapter: PlaceAdapter

    private var isTwoPane = false

    private var selectedPlaceId = -1

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentHomeBinding.bind(view)

        isTwoPane =
            view.findViewById<View>(
                R.id.detailContainer
            ) != null

        selectedPlaceId = savedInstanceState
            ?.getInt("selected_place_id", -1) ?: -1

        setupRecyclerView()

        setupSearch()

        setupExploreButton()

        if (isTwoPane && childFragmentManager.findFragmentById(R.id.detailContainer) == null) {

            val restoredPlace =
                PlaceRepository.places.find {

                    it.id == selectedPlaceId
                }

            val firstPlace = restoredPlace
                ?: PlaceRepository.places.firstOrNull()

            if (firstPlace != null) {

                showPlace(firstPlace, rememberPrevious = false)
            }
        }
    }

    private fun setupRecyclerView() {

        placeAdapter = PlaceAdapter(
            PlaceRepository.places
        ) { place ->
            showPlace(place)
        }

        binding.placesRecyclerView.apply {

            layoutManager = LinearLayoutManager(requireContext())

            setHasFixedSize(false)

            adapter = placeAdapter

            if (!isTwoPane) {

                isNestedScrollingEnabled = false

                post {
                    requestLayout()
                }
            }
        }
    }

    private fun setupSearch() {

        binding.searchInput.doAfterTextChanged { text ->

            val query = text
                ?.toString()
                ?.trim() ?: ""

            filterPlaces(query)
        }
    }

    private fun filterPlaces(query: String) {

        val filteredPlaces =
            PlaceRepository.places.filter { place ->

                place.name.contains(
                    query,
                    ignoreCase = true
                ) ||

                        place.region.contains(
                            query,
                            ignoreCase = true
                        ) ||

                        place.category.contains(
                            query,
                            ignoreCase = true
                        )
            }

        placeAdapter.updateList(filteredPlaces)
    }

    private fun setupExploreButton() {

        binding.btnExplore.setOnClickListener {

            PlaceRepository.places
                .firstOrNull()
                ?.let { place ->

                    showPlace(place)
                }
        }
    }

    private fun showPlace(place: Place, rememberPrevious: Boolean = true) {
        if (isTwoPane) {
            val manager = childFragmentManager
            if (manager.isStateSaved) return
            val tag = "place_${place.id}"
            val current = manager.findFragmentById(R.id.detailContainer)
            if (current?.tag == tag) return

            val transaction = manager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.detailContainer, PlaceDetailFragment.newInstance(place.id), tag)

            if (rememberPrevious && current != null) {
                transaction.addToBackStack(tag)
            }
            transaction.commit()
        } else {
            openDetailActivity(place)
        }
        selectedPlaceId = place.id
    }

    private fun openDetailActivity(place: Place) {

        val intent = Intent(
            requireContext(),
            DetailActivity::class.java
        )

        intent.putExtra("id", place.id)

        intent.putExtra("name", place.name)

        intent.putExtra("region", place.region)

        intent.putExtra("category", place.category)

        intent.putExtra(
            "description",
            place.description
        )

        intent.putExtra("image", place.image)

        intent.putExtra("price", place.price)

        startActivity(intent)
    }

    override fun onSaveInstanceState(outState: Bundle) {

        outState.putInt(
            "selected_place_id",
            childFragmentManager.findFragmentById(R.id.detailContainer)
                ?.tag?.removePrefix("place_")?.toIntOrNull() ?: selectedPlaceId
        )

        super.onSaveInstanceState(outState)
    }

    override fun onDestroyView() {

        _binding?.placesRecyclerView?.adapter = null

        super.onDestroyView()

        _binding = null
    }
}