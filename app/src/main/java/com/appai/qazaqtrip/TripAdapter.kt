package com.appai.qazaqtrip

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.appai.qazaqtrip.databinding.ItemTripBinding
import java.text.NumberFormat
import java.util.Locale

class TripAdapter(
    private val onEdit: (Trip) -> Unit,
    private val onDelete: (Trip) -> Unit,
    private val onCompleted: (Trip, Boolean) -> Unit,
    private val onChecklist: (Trip) -> Unit
) : ListAdapter<
        Trip,
        TripAdapter.TripViewHolder
        >(TripDiffCallback()) {

    inner class TripViewHolder(
        private val binding: ItemTripBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(trip: Trip) {

            binding.tripTitle.text = trip.title

            binding.tripDestination.text = trip.destination

            binding.tripDate.text = trip.date

            binding.tripInfo.text =
                "${trip.people} адам · ${trip.days} күн"

            val formattedBudget = NumberFormat
                .getIntegerInstance(Locale("ru", "RU"))
                .format(trip.totalBudget)

            binding.tripBudget.text =
                "$formattedBudget ₸"

            binding.checkCompleted
                .setOnCheckedChangeListener(null)

            binding.checkCompleted.isChecked =
                trip.completed

            binding.checkCompleted
                .setOnCheckedChangeListener { _, checked ->

                    onCompleted(trip, checked)
                }

            binding.btnEdit.setOnClickListener {

                onEdit(trip)
            }

            binding.btnDelete.setOnClickListener {

                onDelete(trip)
            }

            binding.btnChecklist.setOnClickListener {

                onChecklist(trip)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TripViewHolder {

        val binding = ItemTripBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return TripViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TripViewHolder,
        position: Int
    ) {

        holder.bind(getItem(position))
    }

    class TripDiffCallback : DiffUtil.ItemCallback<Trip>() {

        override fun areItemsTheSame(
            oldItem: Trip,
            newItem: Trip
        ): Boolean {

            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Trip,
            newItem: Trip
        ): Boolean {

            return oldItem == newItem
        }
    }
}