package com.myremote.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SettingsRemote
import androidx.compose.material.icons.filled.Tune
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/** One tile on the home screen = one area of the app. */
data class Category(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Color,
    val step: String,
    val features: List<String>,
)

/** The 10 categories. Each lists the features planned, and which build step delivers them. */
val CATEGORIES = listOf(
    Category(
        "tv", "TV Remote", "D-pad, keyboard, volume, mouse",
        Icons.Filled.SettingsRemote, Color(0xFF5B8DEF), "Step 5",
        listOf(
            "Power, D-pad + OK, Back, Home, Menu",
            "Volume & mute, Channel +/-",
            "Play / Pause / Stop / Rewind / Forward",
            "Keyboard typing to TV",
            "Mouse / cursor (trackpad) mode",
            "Voice / mic search",
        ),
    ),
    Category(
        "tvapps", "TV Shortcuts", "Open apps, favourites, source",
        Icons.Filled.Apps, Color(0xFF9B6CEF), "Step 5",
        listOf(
            "One-tap Netflix / YouTube / Prime / Hotstar",
            "Favourites grid",
            "Resume watching",
            "HDMI / source switch",
            "Screenshot",
        ),
    ),
    Category(
        "ac", "AC Control", "On/off, temp, mode, fan, timer",
        Icons.Filled.AcUnit, Color(0xFF3FB6E0), "Step 4",
        listOf(
            "Power on / off",
            "Temperature up / down",
            "Mode: cool / fan / dry / auto",
            "Fan speed & swing",
            "Timer, turbo, eco",
            "Saved presets",
        ),
    ),
    Category(
        "rgb", "RGB Lights", "Colour, brightness, moods",
        Icons.Filled.Lightbulb, Color(0xFFE0617A), "Step 6",
        listOf(
            "On / off, brightness",
            "Colour picker, warm / cool",
            "Moods: party / focus / movie",
            "Effects: fade / strobe / music",
            "Group by room",
        ),
    ),
    Category(
        "scenes", "Scenes", "One tap, many devices",
        Icons.Filled.AutoAwesome, Color(0xFFF2A93B), "Step 7",
        listOf(
            "Movie Night, Good Morning",
            "Leaving (all off), Cricket, Sleep",
            "Custom scene builder",
        ),
    ),
    Category(
        "schedules", "Schedules", "Timers & automatic actions",
        Icons.Filled.Schedule, Color(0xFF4FC3A1), "Step 7",
        listOf(
            "AC on 9:15 AM weekdays",
            "TV auto-off at midnight",
            "Sleep timer",
            "Kids' time limit",
        ),
    ),
    Category(
        "rooms", "Rooms", "All devices, by room",
        Icons.Filled.MeetingRoom, Color(0xFF7E8CE0), "Step 3",
        listOf(
            "Living Room / Office / Bedroom",
            "One dashboard",
            "Device status",
        ),
    ),
    Category(
        "anywhere", "From Anywhere", "Control home from outside",
        Icons.Filled.Public, Color(0xFF52A9F0), "Step 9",
        listOf(
            "Turn off home TV from office",
            "Safe tunnel (Tailscale)",
            "Needs one always-on device at home",
        ),
    ),
    Category(
        "themes", "Themes", "Look & personalisation",
        Icons.Filled.Palette, Color(0xFFC77DE0), "Step 8",
        listOf(
            "Dark / light / AMOLED black",
            "Accent colours",
            "Custom button layout",
            "Home-screen widget",
            "Big-button mode for elders",
        ),
    ),
    Category(
        "extras", "Smart Extras", "Logs, voice, lock, backup",
        Icons.Filled.Tune, Color(0xFF8AA0B2), "Step 8",
        listOf(
            "Usage log (TV on 5h today)",
            "Voice commands",
            "Backup / restore config",
            "PIN / fingerprint lock",
            "Quick-settings tile",
        ),
    ),
)
