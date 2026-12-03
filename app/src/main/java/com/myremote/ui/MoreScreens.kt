package com.myremote.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// ---------- shared small pieces ----------

@Composable
private fun ScreenColumn(content: @Composable () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 28.dp),
    ) { content() }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 18.dp, bottom = 10.dp),
    )
}

@Composable
private fun <T> GridRows(items: List<T>, columns: Int, spacing: Dp = 10.dp, content: @Composable (T) -> Unit) {
    items.chunked(columns).forEach { rowItems ->
        Row(Modifier.fillMaxWidth().padding(bottom = spacing), horizontalArrangement = Arrangement.spacedBy(spacing)) {
            rowItems.forEach { Box(Modifier.weight(1f)) { content(it) } }
            repeat(columns - rowItems.size) { Spacer(Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun Card(onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    val base = Modifier.fillMaxWidth()
    val shape = RoundedCornerShape(16.dp)
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    if (onClick != null) {
        Surface(onClick = onClick, shape = shape, color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp, border = border, modifier = base) { content() }
    } else {
        Surface(shape = shape, color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp, border = border, modifier = base) { content() }
    }
}

@Composable
private fun SwitchRow(title: String, sub: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun AddButton(text: String, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Icon(Icons.Filled.Add, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}

// ---------- 2. TV Shortcuts ----------

@Composable
fun TvShortcutsScreen() {
    val toast = rememberToaster()
    val apps = listOf(
        "Netflix" to Color(0xFFE50914), "YouTube" to Color(0xFFFF3D3D),
        "Prime Video" to Color(0xFF00A8E1), "Hotstar" to Color(0xFF1F80E0),
        "Spotify" to Color(0xFF1DB954), "Disney+" to Color(0xFF4B6CFF),
    )
    ScreenColumn {
        Hint("Open apps and switch source in one tap. Wiring to your TCL comes in Step 5.")
        SectionTitle("Apps")
        GridRows(apps, columns = 2) { (name, color) ->
            Surface(
                onClick = { toast("Opening $name") },
                shape = RoundedCornerShape(16.dp),
                color = color.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, color.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth().height(80.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(name, color = color, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        SectionTitle("Source")
        GridRows(listOf("HDMI 1", "HDMI 2", "TV", "AV"), columns = 2) { s ->
            OutlinedButton(onClick = { toast("Source: $s") }, modifier = Modifier.fillMaxWidth()) { Text(s) }
        }
        SectionTitle("Quick")
        Button(onClick = { toast("Screenshot taken") }, modifier = Modifier.fillMaxWidth()) { Text("Screenshot") }
    }
}

// ---------- 4. RGB Lights ----------

@Composable
fun RgbScreen() {
    val toast = rememberToaster()
    var power by remember { mutableStateOf(true) }
    var brightness by remember { mutableFloatStateOf(70f) }
    var selected by remember { mutableStateOf(Color(0xFF4F7CFF)) }
    val swatches = listOf(
        Color(0xFFFF4D4D), Color(0xFFFF9F40), Color(0xFFFFE04D), Color(0xFF49E06B), Color(0xFF49C6E0),
        Color(0xFF4F7CFF), Color(0xFFB04DFF), Color(0xFFFF4DA6), Color(0xFFFFFFFF),
    )
    ScreenColumn {
        Hint("Colour, brightness and moods. Wiring to your lights comes in Step 6.")
        Spacer(Modifier.height(4.dp))
        Card {
            Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(if (power) "Lights ON" else "Lights OFF", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.weight(1f))
                Switch(checked = power, onCheckedChange = { power = it; toast(if (it) "Lights ON" else "Lights OFF") })
            }
        }
        SectionTitle("Brightness  ${brightness.toInt()}%")
        Slider(
            value = brightness,
            onValueChange = { brightness = it },
            valueRange = 0f..100f,
            onValueChangeFinished = { toast("Brightness ${brightness.toInt()}%") },
        )
        SectionTitle("Colour")
        GridRows(swatches, columns = 5, spacing = 12.dp) { c ->
            Surface(
                onClick = { selected = c; toast("Colour set") },
                shape = CircleShape,
                color = c,
                border = if (c == selected) BorderStroke(3.dp, MaterialTheme.colorScheme.onSurface) else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.size(46.dp),
            ) {}
        }
        SectionTitle("White")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = { toast("Warm white") }, modifier = Modifier.weight(1f)) { Text("Warm") }
            OutlinedButton(onClick = { toast("Cool white") }, modifier = Modifier.weight(1f)) { Text("Cool") }
        }
        SectionTitle("Moods")
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Party", "Focus", "Movie", "Relax").forEach { m ->
                FilterChip(selected = false, onClick = { toast("Mood: $m") }, label = { Text(m) })
            }
        }
        SectionTitle("Effects")
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Steady", "Fade", "Strobe", "Music").forEach { e ->
                FilterChip(selected = false, onClick = { toast("Effect: $e") }, label = { Text(e) })
            }
        }
    }
}

// ---------- 5. Scenes ----------

@Composable
fun ScenesScreen() {
    val toast = rememberToaster()
    val scenes = listOf(
        Triple("Movie Night", "TV on • Netflix • lights dim • AC 24°", Color(0xFF6C5CE7)),
        Triple("Good Morning", "Lights on • news on TV", Color(0xFFFFA726)),
        Triple("Leaving", "Everything off", Color(0xFFEF5350)),
        Triple("Cricket", "TV on • sports app", Color(0xFF26A69A)),
        Triple("Sleep", "Everything off • AC sleep mode", Color(0xFF42A5F5)),
    )
    ScreenColumn {
        Hint("One tap runs many devices. Full automation is built in Step 7.")
        scenes.forEach { (title, desc, color) ->
            Card(onClick = { toast("Running \"$title\"…") }) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(46.dp).clip(CircleShape).background(color.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center,
                    ) { Text(title.first().toString(), color = color, fontWeight = FontWeight.Bold) }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        }
        Spacer(Modifier.height(4.dp))
        AddButton("Create scene") { toast("Create a new scene") }
    }
}

// ---------- 6. Schedules ----------

@Composable
fun SchedulesScreen() {
    val toast = rememberToaster()
    val items = listOf(
        "AC on" to "9:15 AM • Mon–Fri",
        "TV off" to "12:00 AM • daily",
        "Lights off" to "11:30 PM • daily",
        "Sleep timer" to "1 hour",
    )
    val states = remember { mutableStateListOf(true, true, false, false) }
    ScreenColumn {
        Hint("Timers and automatic actions. The engine that runs them is built in Step 7.")
        items.forEachIndexed { i, (title, sub) ->
            SwitchRow(title, sub, states[i]) { states[i] = it; toast(if (it) "$title scheduled" else "$title off") }
        }
        Spacer(Modifier.height(8.dp))
        AddButton("Add schedule") { toast("Add a new schedule") }
    }
}

// ---------- 7. Rooms ----------

@Composable
fun RoomsScreen() {
    val toast = rememberToaster()
    val rooms = listOf(
        Triple("Living Room", "TV, RGB lights", Color(0xFF5B8DEF)),
        Triple("Office", "AC", Color(0xFF3FB6E0)),
        Triple("Bedroom", "No devices yet", Color(0xFF8AA0B2)),
    )
    ScreenColumn {
        Hint("Group your devices by room. Adding real devices comes in Step 3.")
        rooms.forEach { (name, devices, color) ->
            Card(onClick = { toast("Open $name") }) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(12.dp).clip(CircleShape).background(color))
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text(devices, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        }
        AddButton("Add room") { toast("Add a new room") }
    }
}

// ---------- 8. From Anywhere ----------

@Composable
fun AnywhereScreen() {
    val toast = rememberToaster()
    ScreenColumn {
        Hint("Control your home devices from outside, safely. This is the advanced Step 9.")
        Card {
            Column(Modifier.padding(18.dp)) {
                Text("Status: Not connected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(6.dp))
                Text(
                    "To control home from Hyderabad, one small always-on device stays at home and a safe private tunnel (Tailscale) connects your phone to it.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(14.dp))
                Button(onClick = { toast("Set up remote access (Step 9)") }, modifier = Modifier.fillMaxWidth()) {
                    Text("Set up remote access")
                }
            }
        }
        SectionTitle("How it works")
        listOf(
            "1.  Keep one old phone on at home, on home Wi-Fi.",
            "2.  Install the safe tunnel (Tailscale) on both phones.",
            "3.  Control the home TV, AC and lights from anywhere.",
        ).forEach {
            Text(it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 6.dp))
        }
    }
}

// ---------- 9. Themes (this one really works) ----------

@Composable
fun ThemesScreen() {
    val toast = rememberToaster()
    ScreenColumn {
        Hint("Make it yours. These settings take effect right away.")
        SectionTitle("Appearance")
        listOf(
            ThemeMode.SYSTEM to "System default",
            ThemeMode.LIGHT to "Light",
            ThemeMode.DARK to "Dark",
        ).forEach { (mode, label) ->
            Row(
                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(selected = AppSettings.theme == mode, onClick = { AppSettings.theme = mode })
                Spacer(Modifier.width(8.dp))
                Text(label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        SwitchRow("Pure black (AMOLED)", "Deepest dark — saves battery on OLED screens", AppSettings.amoled) {
            AppSettings.amoled = it
            toast(if (it) "AMOLED on" else "AMOLED off")
        }
        SectionTitle("Accent colour")
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AccentChoices.forEach { c ->
                Surface(
                    onClick = { AppSettings.accent = c; toast("Accent updated") },
                    shape = CircleShape,
                    color = c,
                    border = if (c == AppSettings.accent) BorderStroke(3.dp, MaterialTheme.colorScheme.onSurface) else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.size(42.dp),
                ) {}
            }
        }
        SectionTitle("Feedback")
        SwitchRow("Vibrate on button press", "A short buzz when you tap a button", AppSettings.vibrate) {
            AppSettings.vibrate = it
            toast(if (it) "Vibration on" else "Vibration off")
        }
        SwitchRow("Click sound", "A soft click when you tap a button", AppSettings.sound) {
            AppSettings.sound = it
            toast(if (it) "Sound on" else "Sound off")
        }
        SwitchRow("Big buttons", "Larger controls, easier for elders", AppSettings.bigButtons) {
            AppSettings.bigButtons = it
            toast(if (it) "Big buttons on" else "Big buttons off")
        }
    }
}

// ---------- 10. Smart Extras ----------

@Composable
fun ExtrasScreen() {
    val toast = rememberToaster()
    var lock by remember { mutableStateOf(false) }
    ScreenColumn {
        Hint("Handy tools. These grow as the app does.")
        SectionTitle("Tools")
        Surface(onClick = { toast("No usage yet — logs start once devices are wired") }, color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(vertical = 12.dp)) {
                Text("Usage log", style = MaterialTheme.typography.bodyLarge)
                Text("How much each device was used", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Surface(onClick = { toast("Voice commands (coming soon)") }, color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(vertical = 12.dp)) {
                Text("Voice commands", style = MaterialTheme.typography.bodyLarge)
                Text("Say \"Turn on the AC\"", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        SwitchRow("App lock", "Ask for PIN / fingerprint to open", lock) { lock = it; toast(if (it) "App lock on" else "App lock off") }
        SectionTitle("Backup")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = { toast("Settings backed up") }, modifier = Modifier.weight(1f)) { Text("Back up") }
            OutlinedButton(onClick = { toast("Settings restored") }, modifier = Modifier.weight(1f)) { Text("Restore") }
        }
    }
}
