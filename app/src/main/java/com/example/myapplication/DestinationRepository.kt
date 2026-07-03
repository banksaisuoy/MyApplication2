package com.example.myapplication

class DestinationRepository {
    fun getDestinations(): List<Destination> {
        return listOf(
            Destination(
                id = "1",
                title = "Paris, France",
                description = "The city of light, famous for its cafe culture and the Eiffel Tower.",
                imageUrl = "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?auto=format&fit=crop&w=1000&q=80"
            ),
            Destination(
                id = "2",
                title = "Kyoto, Japan",
                description = "Famous for its classical Buddhist temples, as well as gardens, imperial palaces, Shinto shrines and traditional wooden houses.",
                imageUrl = "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?auto=format&fit=crop&w=1000&q=80"
            ),
            Destination(
                id = "3",
                title = "Santorini, Greece",
                description = "Known for its white-washed, cubiform houses with blue accents, steep cliffs and beautiful sunsets.",
                imageUrl = "https://images.unsplash.com/photo-1613395877344-13d4a8e0d49e?auto=format&fit=crop&w=1000&q=80"
            ),
            Destination(
                id = "4",
                title = "New York City, USA",
                description = "The city that never sleeps, known for Times Square, Broadway, and Central Park.",
                imageUrl = "https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9?auto=format&fit=crop&w=1000&q=80"
            ),
            Destination(
                id = "5",
                title = "Machu Picchu, Peru",
                description = "An Incan citadel set high in the Andes Mountains in Peru, renowned for its sophisticated dry-stone walls.",
                imageUrl = "https://images.unsplash.com/photo-1526392060635-9d6019884377?auto=format&fit=crop&w=1000&q=80"
            ),
            Destination(
                id = "6",
                title = "Bali, Indonesia",
                description = "Known for its forested volcanic mountains, iconic rice paddies, beaches and coral reefs.",
                imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4?auto=format&fit=crop&w=1000&q=80"
            )
        )
    }
}
