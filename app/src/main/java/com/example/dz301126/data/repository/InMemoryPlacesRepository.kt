package com.example.dz301126.data.repository

import com.example.dz301126.data.model.Place

class InMemoryPlacesRepository : PlacesRepository {

    private val items = mutableListOf<Place>()
    private var nextId = 0

    init {
        items.add(Place.Header("Текстуры"))
        items.add(Place.Card(nextId++, "Текстура1", "tekstura1"))
        items.add(Place.Card(nextId++, "Текстура2", "tekstura2"))
        items.add(Place.Card(nextId++, "Текстура3", "tekstura3"))
    }

    override fun getPlaces(): List<Place> = items.toList()

    override fun addCard(): List<Place> {
        val nextNumber = items.count { it is Place.Card } + 1
        items.add(
            Place.Card(
                id = nextId++,
                title = "Текстура $nextNumber",
                imageName = "remont"
            )
        )
        return items.toList()
    }

    override fun move(from: Int, to: Int): List<Place> {
        if (from !in items.indices || to !in items.indices) return items.toList()
        if (items[from] is Place.Header || items[to] is Place.Header) return items.toList()

        val item = items.removeAt(from)
        items.add(to, item)
        return items.toList()
    }

    override fun dismiss(position: Int): List<Place> {
        if (position !in items.indices) return items.toList()
        if (items[position] is Place.Header) return items.toList()

        items.removeAt(position)
        return items.toList()
    }

    override fun toggleLike(id: Int): List<Place> {
        val index = items.indexOfFirst { it is Place.Card && it.id == id }
        if (index == -1) return items.toList()

        val card = items[index] as Place.Card
        items[index] = card.copy(isLiked = !card.isLiked)
        return items.toList()
    }
}