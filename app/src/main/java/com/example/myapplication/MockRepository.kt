package com.example.myapplication

interface Repository {
    fun getItems(): List<Item>
}

class MockRepositoryImpl : Repository {
    override fun getItems(): List<Item> {
        return listOf(
            Item(1, "Sunset Boulevard", "A breathtaking view of the setting sun over the ocean.", R.color.sunset),
            Item(2, "Forest Retreat", "A calming escape into the deep green woods.", R.color.forest),
            Item(3, "Ocean Breeze", "Feel the cool wind and crashing waves.", R.color.ocean),
            Item(4, "Mountain Peak", "High above the clouds with crisp, fresh air.", R.color.mountain),
            Item(5, "Desert Dunes", "Golden sands stretching as far as the eye can see.", R.color.desert),
            Item(6, "City Lights", "The vibrant energy of a metropolis at night.", R.color.city),
            Item(7, "Autumn Leaves", "Crisp air and vibrant colors of the changing seasons.", R.color.autumn),
            Item(8, "Winter Wonderland", "A peaceful, snow-covered landscape.", R.color.winter),
            Item(9, "Spring Blossom", "New life blooming with vibrant pinks and whites.", R.color.spring),
            Item(10, "Summer Field", "Endless fields of gold and green under a blue sky.", R.color.summer)
        )
    }
}
