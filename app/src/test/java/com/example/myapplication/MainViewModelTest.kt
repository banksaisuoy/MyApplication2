package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun loadDestinations_updatesLiveData() {
        // Arrange
        val repository = DestinationRepository()
        val viewModel = MainViewModel(repository)

        // Act
        viewModel.loadDestinations()

        // Assert
        val destinations = viewModel.destinations.value
        assertNotNull(destinations)
        assertEquals(6, destinations?.size)
        assertEquals("Paris, France", destinations?.get(0)?.title)
    }
}
