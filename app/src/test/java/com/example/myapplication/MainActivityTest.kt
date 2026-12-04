package com.example.myapplication

import android.os.Build
import android.widget.TextView
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.TIRAMISU])
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testTextViewContent() {
        activityRule.scenario.onActivity { activity ->
            val textView = activity.findViewById<TextView>(R.id.textView)
            assertEquals("Hello World!", textView.text.toString())
        }
    }
}
