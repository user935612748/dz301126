package com.example.dz301126.data.model

sealed class Place {

    data class Header(
        val title: String
    ) : Place()

    data class Card(
        val id: Int,
        val title: String,
        val imageName: String,
        val isLiked: Boolean = false
    ) : Place()
}