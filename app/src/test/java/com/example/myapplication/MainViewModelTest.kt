package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun `viewModel loads items on init`() {
        // Arrange
        val mockItems = listOf(Item(1, "Test", "Desc", R.color.sunset))
        val repository = object : Repository {
            override fun getItems() = mockItems
        }

        // Act
        val viewModel = MainViewModel(repository)
        viewModel.items.observeForever {} // Trigger livedata

        // Assert
        assertEquals(mockItems, viewModel.items.value)
    }
}
