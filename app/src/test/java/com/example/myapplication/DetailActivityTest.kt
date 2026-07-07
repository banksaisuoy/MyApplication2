package com.example.myapplication

import android.content.Intent
import android.os.Build
import android.widget.TextView
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class DetailActivityTest {

    @Test
    fun testDetailActivityDisplaysItem() {
        val item = Item(99, "Test Title", "Test Description", "http://example.com/image.jpg")
        val intent = Intent(ApplicationProvider.getApplicationContext(), DetailActivity::class.java).apply {
            putExtra("ITEM_EXTRA", item)
        }

        val activity = Robolectric.buildActivity(DetailActivity::class.java, intent).create().resume().get()

        val titleView = activity.findViewById<TextView>(R.id.detailTitle)
        val descView = activity.findViewById<TextView>(R.id.detailDescription)

        assertNotNull(titleView)
        assertNotNull(descView)
        assertEquals("Test Title", titleView.text.toString())
        assertEquals("Test Description", descView.text.toString())
    }
}
