package com.example.dz301126.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.dz301126.databinding.ItemHeaderBinding
import com.example.dz301126.databinding.ItemPlaceCardBinding
import com.example.dz301126.ui.model.PlaceUi

class PlacesAdapter(
    private val onLikeClick: (Int) -> Unit
) : ListAdapter<PlaceUi, RecyclerView.ViewHolder>(DiffCallback) {

    override fun getItemViewType(position: Int): Int = when (getItem(position)) {
        is PlaceUi.Card -> TYPE_PLACE
        is PlaceUi.Header -> TYPE_HEADER
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_PLACE -> CardViewHolder(
                ItemPlaceCardBinding.inflate(inflater, parent, false),
                onLikeClick
            )
            else -> HeaderViewHolder(
                ItemHeaderBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is PlaceUi.Card -> (holder as CardViewHolder).bind(item)
            is PlaceUi.Header -> (holder as HeaderViewHolder).bind(item)
        }
    }

    class CardViewHolder(
        private val binding: ItemPlaceCardBinding,
        private val onLikeClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PlaceUi.Card) {
            binding.textTitle.text = item.title
            binding.imagePlace.setImageResource(item.imageRes)
            binding.iconLike.setImageResource(
                if (item.isLiked) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )
            binding.iconLike.setOnClickListener { onLikeClick(item.id) }
        }
    }

    class HeaderViewHolder(
        private val binding: ItemHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PlaceUi.Header) {
            binding.textHeader.text = item.title
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<PlaceUi>() {

        override fun areItemsTheSame(oldItem: PlaceUi, newItem: PlaceUi): Boolean = when (oldItem) {
            is PlaceUi.Header if newItem is PlaceUi.Header -> true
            is PlaceUi.Card if newItem is PlaceUi.Card -> oldItem.id == newItem.id
            else -> false
        }

        override fun areContentsTheSame(oldItem: PlaceUi, newItem: PlaceUi): Boolean =
            oldItem == newItem
    }

    companion object {
        const val TYPE_PLACE = 0
        const val TYPE_HEADER = 1
    }
}