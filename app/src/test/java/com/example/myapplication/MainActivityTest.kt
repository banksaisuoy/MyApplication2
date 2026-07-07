package com.example.myapplication

import android.os.Build
import android.widget.TextView
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {
    @Test
    fun activity_initialization_and_ui_isCorrect() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().resume().get()
        assertNotNull(activity)
        val tvMessage = activity.findViewById<TextView>(R.id.tvMessage)
        assertNotNull(tvMessage)
        assertEquals(activity.getString(R.string.app_name), tvMessage.text.toString())
        assertEquals(android.view.View.VISIBLE, tvMessage.visibility)
    }
}
