package com.example.myapplication

import java.io.Serializable

data class Item(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl: String
) : Serializable

object MockData {
    val items = listOf(
        Item(1, "Mountain View", "A beautiful view of the mountains.", "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?q=80&w=600&auto=format&fit=crop"),
        Item(2, "City Lights", "The city that never sleeps.", "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?q=80&w=600&auto=format&fit=crop"),
        Item(3, "Ocean Breeze", "Relaxing waves on a sunny day.", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=600&auto=format&fit=crop"),
        Item(4, "Forest Trail", "A serene walk through the woods.", "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?q=80&w=600&auto=format&fit=crop"),
        Item(5, "Desert Dunes", "Golden sand under the hot sun.", "https://images.unsplash.com/photo-1509316785289-025f5b846b35?q=80&w=600&auto=format&fit=crop")
    )
}
