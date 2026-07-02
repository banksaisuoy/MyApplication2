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
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @Test
    fun `MainActivity creates successfully and displays Hello World`() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().visible().get()
        assertNotNull(activity)

        val textView = activity.findViewById<TextView>(R.id.textView)
        assertNotNull(textView)
        assertEquals("Hello World!", textView.text.toString())
    }
}
