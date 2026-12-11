package com.appai.qazaqtrip

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.appai.qazaqtrip.databinding.FragmentProfileBinding
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import android.content.Intent

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private var _binding: FragmentProfileBinding? = null

    private val binding get() = _binding!!

    private lateinit var database: AppDatabase

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentProfileBinding.bind(view)

        binding.btnAbout.setOnClickListener {

            val intent = Intent(
                requireContext(),
                AboutActivity::class.java
            )

            startActivity(intent)
        }

        database = AppDatabase.getDatabase(
            requireContext()
        )

        observeStatistics()

        updateFavoritesCount()

        setupThemeSwitch()
    }

    private fun setupThemeSwitch() {

        binding.switchDarkMode.isChecked =
            ThemeManager.isDarkMode(requireContext())

        binding.switchDarkMode
            .setOnCheckedChangeListener { _, isChecked ->

                ThemeManager.setDarkMode(
                    requireContext(),
                    isChecked
                )
            }
    }

    private fun observeStatistics() {

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                database.tripDao()
                    .getAllTrips()
                    .collect { trips ->

                        val total = trips.size

                        val completed = trips.count {
                            it.completed
                        }

                        val planned = total - completed

                        val totalBudget = trips.sumOf {
                            it.totalBudget
                        }

                        binding.totalTripsCount.text =
                            total.toString()

                        binding.completedTripsCount.text =
                            completed.toString()

                        binding.plannedTripsCount.text =
                            planned.toString()

                        val formattedBudget = NumberFormat
                            .getIntegerInstance(
                                Locale("ru", "RU")
                            )
                            .format(totalBudget)

                        binding.profileTotalBudget.text =
                            "$formattedBudget ₸"

                        updateProgress(total, completed)
                    }
            }
        }
    }

    private fun updateProgress(
        total: Int,
        completed: Int
    ) {

        val percent = if (total > 0) {

            (completed.toDouble() / total * 100)
                .toInt()

        } else {

            0
        }

        binding.tripProgress.setProgressCompat(
            percent,
            true
        )

        binding.progressText.text =
            "$completed / $total саяхат аяқталды"

        binding.progressPercent.text =
            "$percent%"
    }

    private fun updateFavoritesCount() {

        val preferences = requireContext()
            .getSharedPreferences(
                "favorites",
                Context.MODE_PRIVATE
            )

        val count = PlaceRepository.places.count { place ->

            preferences.getBoolean(
                "place_${place.id}",
                false
            )
        }

        _binding?.favoriteCount?.text =
            count.toString()
    }

    override fun onResume() {
        super.onResume()

        updateFavoritesCount()
    }

    override fun onDestroyView() {

        _binding?.switchDarkMode
            ?.setOnCheckedChangeListener(null)

        super.onDestroyView()

        _binding = null
    }
}