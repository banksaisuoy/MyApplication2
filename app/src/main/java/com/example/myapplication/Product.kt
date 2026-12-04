package com.example.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val imageUrl: String
) : Parcelable

object MockData {
    fun getProducts(): List<Product> {
        return listOf(
            Product(
                1,
                "Modern Chair",
                "A sleek, comfortable chair perfect for any contemporary living room or office. Ergonomically designed for long hours of sitting.",
                129.99,
                "https://images.unsplash.com/photo-1503602642458-232111445657?w=500&q=80"
            ),
            Product(
                2,
                "Minimalist Desk",
                "A clean and spacious desk with a solid wood top and metal legs. Great for a productive workspace.",
                249.50,
                "https://images.unsplash.com/photo-1518455027359-f3f8164ba6bd?w=500&q=80"
            ),
            Product(
                3,
                "Cozy Sofa",
                "A plush, 3-seater sofa that invites you to relax. Upholstered in premium, easy-to-clean fabric.",
                599.00,
                "https://images.unsplash.com/photo-1524758631624-e2822e304c36?w=500&q=80"
            ),
            Product(
                4,
                "Abstract Wall Art",
                "A stunning piece of abstract art to add a pop of color to your walls. Printed on high-quality canvas.",
                85.00,
                "https://images.unsplash.com/photo-1513519245088-0e12902e5a38?w=500&q=80"
            ),
            Product(
                5,
                "Ceramic Vase",
                "A beautifully crafted ceramic vase, ideal for holding fresh flowers or as a standalone decorative piece.",
                34.99,
                "https://images.unsplash.com/photo-1581783342308-f792dbdd27c5?w=500&q=80"
            ),
            Product(
                6,
                "Table Lamp",
                "A modern table lamp with an adjustable neck and dimmable LED light. Perfect for reading or working.",
                45.00,
                "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=500&q=80"
            )
        )
    }
}
