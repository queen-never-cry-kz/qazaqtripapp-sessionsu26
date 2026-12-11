package com.appai.qazaqtrip

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.appai.qazaqtrip.databinding.ItemPlaceBinding
import java.util.Locale

class PlaceAdapter(
    private var places: List<Place>,
    private val onPlaceClick: (Place) -> Unit
) : RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>() {

    inner class PlaceViewHolder(
        val binding: ItemPlaceBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PlaceViewHolder {

        val binding = ItemPlaceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PlaceViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return places.size
    }

    override fun onBindViewHolder(
        holder: PlaceViewHolder,
        position: Int
    ) {

        val place = places[position]

        with(holder.binding) {

            placeImage.setImageResource(place.image)
            placeName.text = place.name
            placeRegion.text = place.region
            placeCategory.text = place.category

            placePrice.text = String.format(
                Locale.US,
                "%,d ₸ бастап",
                place.price
            ).replace(',', ' ')

            btnDetails.setOnClickListener {
                onPlaceClick(place)
            }

            root.setOnClickListener {
                onPlaceClick(place)
            }
        }
    }

    fun updateList(newPlaces: List<Place>) {
        places = newPlaces
        notifyDataSetChanged()
    }
}
