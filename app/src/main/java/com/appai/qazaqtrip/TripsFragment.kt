package com.appai.qazaqtrip

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.appai.qazaqtrip.databinding.FragmentTripsBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class TripsFragment : Fragment(R.layout.fragment_trips) {

    private var _binding: FragmentTripsBinding? = null

    private val binding get() = _binding!!

    private lateinit var database: AppDatabase

    private lateinit var tripAdapter: TripAdapter

    private val createTripLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                showMessage("Саяхат сәтті сақталды")
            }
        }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentTripsBinding.bind(view)

        database = AppDatabase.getDatabase(
            requireContext()
        )

        setupRecyclerView()
        setupButtons()
        observeTrips()
    }

    private fun setupRecyclerView() {

        tripAdapter = TripAdapter(

            onEdit = { trip ->
                editTrip(trip)
            },

            onDelete = { trip ->
                confirmDelete(trip)
            },

            onCompleted = { trip, completed ->
                updateCompleted(trip, completed)
            },

            onChecklist = { trip ->
                openChecklist(trip)
            }
        )

        binding.tripsRecyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        binding.tripsRecyclerView.adapter =
            tripAdapter
    }

    private fun setupButtons() {

        binding.btnCreateTrip.setOnClickListener {

            val intent = Intent(
                requireContext(),
                CreateTripActivity::class.java
            )

            createTripLauncher.launch(intent)
        }
    }

    private fun observeTrips() {

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                database.tripDao()
                    .getAllTrips()
                    .collect { trips ->

                        tripAdapter.submitList(trips)

                        binding.tripsCount.text =
                            "Барлығы: ${trips.size} саяхат"

                        binding.emptyState.isVisible =
                            trips.isEmpty()

                        binding.tripsRecyclerView.isVisible =
                            trips.isNotEmpty()
                    }
            }
        }
    }

    private fun openChecklist(trip: Trip) {

        val intent = Intent(
            requireContext(),
            ChecklistActivity::class.java
        )

        intent.putExtra("trip_id", trip.id)

        intent.putExtra("trip_title", trip.title)

        startActivity(intent)
    }

    private fun editTrip(trip: Trip) {

        val intent = Intent(
            requireContext(),
            CreateTripActivity::class.java
        )

        intent.putExtra("trip_id", trip.id)

        createTripLauncher.launch(intent)
    }

    private fun confirmDelete(trip: Trip) {

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Саяхатты өшіру")
            .setMessage(
                "\"${trip.title}\" саяхаты және оның дайындық тізімі өшіріледі."
            )
            .setNegativeButton("Бас тарту", null)
            .setPositiveButton("Өшіру") { _, _ ->

                deleteTrip(trip)
            }
            .show()
    }

    private fun deleteTrip(trip: Trip) {

        val context = requireContext().applicationContext

        viewLifecycleOwner.lifecycleScope.launch {

            try {

                database.tripDao().deleteTrip(trip)

                ChecklistRepository.deleteChecklist(
                    context,
                    trip.id
                )

                showMessage("Саяхат өшірілді")

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                showMessage("Өшіру кезінде қате шықты")
            }
        }
    }

    private fun updateCompleted(
        trip: Trip,
        completed: Boolean
    ) {

        viewLifecycleOwner.lifecycleScope.launch {

            try {

                database.tripDao().updateTrip(
                    trip.copy(completed = completed)
                )

                if (completed) {

                    showMessage("Саяхат аяқталды")

                } else {

                    showMessage("Саяхат жоспарға қайтарылды")
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                showMessage("Жаңарту кезінде қате шықты")
            }
        }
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

    override fun onDestroyView() {

        _binding?.tripsRecyclerView?.adapter = null

        super.onDestroyView()

        _binding = null
    }
}