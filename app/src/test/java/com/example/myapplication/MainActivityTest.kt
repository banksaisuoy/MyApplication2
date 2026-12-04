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
    fun testActivityCreatesAndViewsArePresent() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().resume().get()
        assertNotNull(activity)

        val textView = activity.findViewById<TextView>(R.id.main_text)
        assertNotNull(textView)
        assertEquals("Hello World", textView.text.toString())
    }
}
