package com.example.myapplication

object MockDataRepository {
    fun getMockData(): List<FeedItem> {
        val list = mutableListOf<FeedItem>()
        for (i in 1..20) {
            list.add(
                FeedItem(
                    id = i,
                    title = "Breathtaking Item $i",
                    subtitle = "This is a detailed description for item $i, designed to span multiple lines and look amazing.",
                    imageUrl = "https://picsum.photos/seed/$i/200/200"
                )
            )
        }
        return list
    }
}
