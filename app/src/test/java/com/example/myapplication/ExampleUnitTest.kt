package com.example.myapplication

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun counterLogic_increment_isCorrect() {
        val logic = CounterLogic()
        assertEquals(0, logic.getCount())

        val newCount = logic.increment()
        assertEquals(1, newCount)
        assertEquals(1, logic.getCount())

        logic.increment()
        assertEquals(2, logic.getCount())
    }
}
