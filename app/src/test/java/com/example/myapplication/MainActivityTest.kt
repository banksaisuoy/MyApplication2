package com.example.myapplication

import android.content.Intent
import android.os.Build
import androidx.recyclerview.widget.RecyclerView
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @Test
    fun testRecyclerViewIsPopulated() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().resume().get()
        val recyclerView = activity.findViewById<RecyclerView>(R.id.recyclerView)

        assertNotNull(recyclerView)
        assertEquals(MockData.items.size, recyclerView.adapter?.itemCount)
    }

    @Test
    fun testItemClickLaunchesDetailActivity() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().resume().get()
        val recyclerView = activity.findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.measure(0, 0)
        recyclerView.layout(0, 0, 1000, 1000)

        val viewHolder = recyclerView.findViewHolderForAdapterPosition(0)
        assertNotNull(viewHolder)

        viewHolder?.itemView?.performClick()

        val expectedIntent = Intent(activity, DetailActivity::class.java)
        val actualIntent = shadowOf(activity).nextStartedActivity

        assertNotNull(actualIntent)
        assertEquals(expectedIntent.component, actualIntent.component)

        val extra = actualIntent.getSerializableExtra("ITEM_EXTRA") as Item
        assertEquals(MockData.items[0], extra)
    }
}
