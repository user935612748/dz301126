package com.example.dz301126.ui.model

import androidx.annotation.DrawableRes
import com.example.dz301126.R
import com.example.dz301126.data.model.Place

sealed class PlaceUi {

    data class Header(
        val title: String
    ) : PlaceUi()

    data class Card(
        val id: Int,
        val title: String,
        @field:DrawableRes val imageRes: Int,
        val isLiked: Boolean
    ) : PlaceUi()
}

fun Place.toUi(): PlaceUi = when (this) {
    is Place.Header -> PlaceUi.Header(title)
    is Place.Card -> PlaceUi.Card(
        id = id,
        title = title,
        imageRes = imageNameToRes(imageName),
        isLiked = isLiked
    )
}

@DrawableRes
private fun imageNameToRes(name: String): Int = when (name) {
    "tekstura1" -> R.drawable.tekstura1
    "tekstura2" -> R.drawable.tekstura2
    "tekstura3" -> R.drawable.tekstura3
    "remont"    -> R.drawable.remont
    else        -> R.drawable.tekstura1
}