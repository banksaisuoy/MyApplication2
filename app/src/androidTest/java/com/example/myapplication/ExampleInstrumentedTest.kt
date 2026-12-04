package com.example.myapplication

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule

import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Rule

import org.junit.Assert.*

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun useAppContext() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.myapplication", appContext.packageName)
    }

    @Test
    fun testCounterIncrement() {
        // Initial state
        onView(withId(R.id.counterTextView)).check(matches(withText("0")))

        // Click button
        onView(withId(R.id.incrementButton)).perform(click())

        // Check new state
        onView(withId(R.id.counterTextView)).check(matches(withText("1")))

        // Click button again
        onView(withId(R.id.incrementButton)).perform(click())

        // Check new state
        onView(withId(R.id.counterTextView)).check(matches(withText("2")))
    }
}
