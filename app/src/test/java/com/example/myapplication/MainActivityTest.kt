package com.example.myapplication

import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Test
    fun `recyclerView displays correct number of items`() {
        val scenario = ActivityScenario.launch(MainActivity::class.java)

        scenario.onActivity { activity ->
            activity.runOnUiThread {
                val recyclerView = activity.findViewById<RecyclerView>(R.id.recycler_view)
                assertNotNull(recyclerView)

                // Wait for data to be loaded into the adapter.
                val adapter = recyclerView.adapter as ItemAdapter
                assertEquals(10, adapter.itemCount)
            }
        }
    }
}
