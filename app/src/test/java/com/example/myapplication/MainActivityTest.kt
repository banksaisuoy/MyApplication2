package com.example.myapplication

import android.os.Build
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.TIRAMISU])
class MainActivityTest {

    @Test
    fun testActivityLaunchesAndBindsData() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                assertNotNull(activity)

                // Verify the activity's main elements are present
                val recyclerView = activity.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView)
                assertNotNull("RecyclerView should not be null", recyclerView)

                // Verify the adapter and mock data
                val adapter = recyclerView.adapter
                assertNotNull("Adapter should be bound", adapter)
                assertEquals("Adapter should have exactly 20 mocked items", 20, adapter?.itemCount)
            }
        }
    }
}
