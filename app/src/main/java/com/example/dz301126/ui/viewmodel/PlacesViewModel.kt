package com.example.dz301126.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.dz301126.data.model.Place
import com.example.dz301126.data.repository.InMemoryPlacesRepository
import com.example.dz301126.data.repository.PlacesRepository
import com.example.dz301126.ui.model.PlaceUi
import com.example.dz301126.ui.model.toUi

class PlacesViewModel(
    private val repository: PlacesRepository = InMemoryPlacesRepository()
) : ViewModel() {

    private val _items = MutableLiveData<List<PlaceUi>>()
    val items: LiveData<List<PlaceUi>> = _items

    init {
        publish(repository.getPlaces())
    }

    fun onFabClick()                   = publish(repository.addCard())
    fun onItemMove(from: Int, to: Int) = publish(repository.move(from, to))
    fun onItemDismiss(position: Int)   = publish(repository.dismiss(position))
    fun onLikeClick(id: Int)           = publish(repository.toggleLike(id))

    private fun publish(places: List<Place>) {
        _items.value = places.map { it.toUi() }
    }
}