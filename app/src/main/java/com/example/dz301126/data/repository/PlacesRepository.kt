package com.example.dz301126.data.repository

import com.example.dz301126.data.model.Place

interface PlacesRepository {

    fun getPlaces(): List<Place>
    fun addCard(): List<Place>
    fun move(from: Int, to: Int): List<Place>
    fun dismiss(position: Int): List<Place>
    fun toggleLike(id: Int): List<Place>
}