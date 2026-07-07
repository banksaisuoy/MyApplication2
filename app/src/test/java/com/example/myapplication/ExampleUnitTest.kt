package com.example.myapplication

import android.os.Build
import androidx.test.core.app.ApplicationProvider
import android.content.Context
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.TIRAMISU])
class ExampleUnitTest {
    @Test
    fun applicationContext_isCorrect() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("com.example.myapplication", context.packageName)
        assertNotNull(context.resources)
    }
}
