package com.example.myapplication

import android.os.Build
import android.widget.TextView
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.TIRAMISU])
class MainActivityTest {

    @Test
    fun testActivityLaunchAndTextViewVisible() {
        // Build and launch the activity
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().resume().get()

        // Assert the activity is not null
        assertNotNull(activity)

        // Find the TextView and verify its content
        val textView = activity.findViewById<TextView>(R.id.textView)
        assertNotNull("TextView should not be null", textView)
        assertEquals("Hello World!", textView.text.toString())
    }
}