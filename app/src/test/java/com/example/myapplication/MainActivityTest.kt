package com.example.myapplication

import android.os.Build
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @Test
    fun verifyRecyclerView_loadsDestinations() {
        val scenario = ActivityScenario.launch(MainActivity::class.java)

        scenario.onActivity { activity ->
            val recyclerView = activity.findViewById<RecyclerView>(R.id.recyclerView)

            assertNotNull(recyclerView)

            val adapter = recyclerView.adapter
            assertNotNull(adapter)

            // Wait for adapter to process list update (LiveData is observed immediately but ListAdapter needs time to diff)
            // Or since Robolectric executes synchronously in most UI stuff:
            assertEquals(6, adapter?.itemCount)
        }
    }
}
