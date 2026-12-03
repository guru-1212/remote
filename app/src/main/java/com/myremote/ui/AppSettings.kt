package com.myremote.ui

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

/** The default accent colour and the choices shown in the Themes screen. */
val DefaultAccent = Color(0xFF5B8DEF)
val AccentChoices = listOf(
    Color(0xFF5B8DEF), // blue
    Color(0xFF22C3A6), // teal
    Color(0xFFF2A93B), // amber
    Color(0xFFE0617A), // pink
    Color(0xFF9B6CEF), // purple
    Color(0xFF26A69A), // green
)

/**
 * App-wide settings. Each value is backed by Compose state (so screens update
 * automatically) and saved to the phone with SharedPreferences (so it survives
 * app restarts). Call init() once at startup.
 */
object AppSettings {
    private var prefs: SharedPreferences? = null

    private val themeState = mutableStateOf(ThemeMode.SYSTEM)
    private val vibrateState = mutableStateOf(true)
    private val soundState = mutableStateOf(false)
    private val bigButtonsState = mutableStateOf(false)
    private val amoledState = mutableStateOf(false)
    private val accentState = mutableStateOf(DefaultAccent)

    var theme: ThemeMode
        get() = themeState.value
        set(v) { themeState.value = v; prefs?.edit()?.putString("theme", v.name)?.apply() }

    var vibrate: Boolean
        get() = vibrateState.value
        set(v) { vibrateState.value = v; prefs?.edit()?.putBoolean("vibrate", v)?.apply() }

    var sound: Boolean
        get() = soundState.value
        set(v) { soundState.value = v; prefs?.edit()?.putBoolean("sound", v)?.apply() }

    var bigButtons: Boolean
        get() = bigButtonsState.value
        set(v) { bigButtonsState.value = v; prefs?.edit()?.putBoolean("bigButtons", v)?.apply() }

    var amoled: Boolean
        get() = amoledState.value
        set(v) { amoledState.value = v; prefs?.edit()?.putBoolean("amoled", v)?.apply() }

    var accent: Color
        get() = accentState.value
        set(v) { accentState.value = v; prefs?.edit()?.putInt("accent", v.toArgb())?.apply() }

    fun init(ctx: Context) {
        val p = ctx.getSharedPreferences("myremote_settings", Context.MODE_PRIVATE)
        prefs = p
        themeState.value = runCatching { ThemeMode.valueOf(p.getString("theme", ThemeMode.SYSTEM.name)!!) }
            .getOrDefault(ThemeMode.SYSTEM)
        vibrateState.value = p.getBoolean("vibrate", true)
        soundState.value = p.getBoolean("sound", false)
        bigButtonsState.value = p.getBoolean("bigButtons", false)
        amoledState.value = p.getBoolean("amoled", false)
        accentState.value = Color(p.getInt("accent", DefaultAccent.toArgb()))
    }
}
