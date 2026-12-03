package com.myremote.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * App-wide settings kept in memory for the session. Reading these inside a
 * composable makes it react to changes automatically.
 * (Saving them permanently to disk comes with the Room database in Step 3.)
 */
object AppSettings {
    var theme by mutableStateOf(ThemeMode.SYSTEM)
    var vibrate by mutableStateOf(true)
    var bigButtons by mutableStateOf(false)
}
