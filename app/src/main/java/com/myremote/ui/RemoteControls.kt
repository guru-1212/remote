package com.myremote.ui

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.SoundEffectConstants
import android.widget.Toast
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Returns a feedback function for button presses: a short vibration (when the
 * Vibrate setting is on) plus a small on-screen message. Shared by all screens.
 */
@Composable
internal fun rememberToaster(): (String) -> Unit {
    val ctx = LocalContext.current
    val view = LocalView.current
    val vibrator = remember(ctx) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val mgr = ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            mgr.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            ctx.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }
    return { msg ->
        try {
            if (AppSettings.vibrate && vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createOneShot(35, VibrationEffect.DEFAULT_AMPLITUDE))
            }
        } catch (_: Exception) {
            // Some phones restrict vibration; ignore and still show the message.
        }
        if (AppSettings.sound) {
            try { view.playSoundEffect(SoundEffectConstants.CLICK) } catch (_: Exception) {}
        }
        Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
    }
}

/** A small information banner shown at the top of a screen. Shared by all screens. */
@Composable
internal fun Hint(text: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
        )
    }
}

/**
 * A round key with an icon. onClick is the LAST parameter so that trailing-lambda
 * calls like RoundKey(icon, "x") { ... } attach the lambda to onClick.
 */
@Composable
private fun RoundKey(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    size: Dp = 58.dp,
    bg: Color = MaterialTheme.colorScheme.surfaceVariant,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    onClick: () -> Unit,
) {
    val s = if (AppSettings.bigButtons) size * 1.25f else size
    Surface(onClick = onClick, shape = CircleShape, color = bg, modifier = modifier.size(s)) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = label, tint = tint)
        }
    }
}

/** A + / label / - vertical rocker (volume, channel). */
@Composable
private fun Rocker(label: String, upIcon: ImageVector, downIcon: ImageVector, onUp: () -> Unit, onDown: () -> Unit) {
    Surface(shape = RoundedCornerShape(30.dp), color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.width(78.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 6.dp)) {
            RoundKey(upIcon, "$label up", size = 54.dp, bg = Color.Transparent, onClick = onUp)
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            RoundKey(downIcon, "$label down", size = 54.dp, bg = Color.Transparent, onClick = onDown)
        }
    }
}

@Composable
private fun DPad(onUp: () -> Unit, onDown: () -> Unit, onLeft: () -> Unit, onRight: () -> Unit, onOk: () -> Unit) {
    Surface(shape = CircleShape, color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.size(248.dp)) {
        Box(Modifier.fillMaxSize()) {
            RoundKey(Icons.Filled.KeyboardArrowUp, "Up", modifier = Modifier.align(Alignment.TopCenter), size = 64.dp, bg = Color.Transparent, onClick = onUp)
            RoundKey(Icons.Filled.KeyboardArrowDown, "Down", modifier = Modifier.align(Alignment.BottomCenter), size = 64.dp, bg = Color.Transparent, onClick = onDown)
            RoundKey(Icons.Filled.KeyboardArrowLeft, "Left", modifier = Modifier.align(Alignment.CenterStart), size = 64.dp, bg = Color.Transparent, onClick = onLeft)
            RoundKey(Icons.Filled.KeyboardArrowRight, "Right", modifier = Modifier.align(Alignment.CenterEnd), size = 64.dp, bg = Color.Transparent, onClick = onRight)
            Surface(
                onClick = onOk,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.Center).size(92.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("OK", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun RemoteTvScreen() {
    val toast = rememberToaster()
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Hint("Buttons work now (you'll see each press). Wiring to your TCL 43P6L over Wi-Fi comes in Step 5.")
        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            RoundKey(Icons.Filled.Keyboard, "Keyboard") { toast("Keyboard – type on TV") }
            RoundKey(Icons.Filled.PowerSettingsNew, "Power", bg = Color(0xFFD64545), tint = Color.White) { toast("Power") }
            RoundKey(Icons.Filled.Mic, "Voice") { toast("Voice search") }
        }
        Spacer(Modifier.height(22.dp))

        DPad(
            onUp = { toast("Up") }, onDown = { toast("Down") },
            onLeft = { toast("Left") }, onRight = { toast("Right") }, onOk = { toast("OK / Select") },
        )
        Spacer(Modifier.height(22.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
            RoundKey(Icons.AutoMirrored.Filled.ArrowBack, "Back") { toast("Back") }
            RoundKey(Icons.Filled.Home, "Home") { toast("Home") }
            RoundKey(Icons.Filled.Menu, "Menu") { toast("Menu") }
            RoundKey(Icons.Filled.TouchApp, "Mouse") { toast("Mouse / cursor mode") }
        }
        Spacer(Modifier.height(22.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(22.dp)) {
            Rocker("VOL", Icons.Filled.VolumeUp, Icons.Filled.VolumeDown, { toast("Volume +") }, { toast("Volume -") })
            Rocker("CH", Icons.Filled.KeyboardArrowUp, Icons.Filled.KeyboardArrowDown, { toast("Channel +") }, { toast("Channel -") })
        }
        Spacer(Modifier.height(22.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
            RoundKey(Icons.Filled.FastRewind, "Rewind") { toast("Rewind") }
            RoundKey(Icons.Filled.PlayArrow, "Play / Pause", size = 66.dp, bg = MaterialTheme.colorScheme.primaryContainer) { toast("Play / Pause") }
            RoundKey(Icons.Filled.FastForward, "Forward") { toast("Forward") }
            RoundKey(Icons.Filled.VolumeOff, "Mute") { toast("Mute") }
            RoundKey(Icons.Filled.Apps, "Apps") { toast("Open apps") }
        }
    }
}

@Composable
fun AcScreen() {
    val toast = rememberToaster()
    var power by remember { mutableStateOf(false) }
    var temp by remember { mutableIntStateOf(24) }
    var mode by remember { mutableStateOf("Cool") }
    var fan by remember { mutableStateOf("Auto") }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 28.dp),
    ) {
        Hint("Buttons work now. Sending the real infrared signal to your AC comes in Step 4 (TCL first).")
        Spacer(Modifier.height(16.dp))

        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp, modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.PowerSettingsNew, contentDescription = null, tint = if (power) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.width(12.dp))
                Text(if (power) "AC is ON" else "AC is OFF", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.weight(1f))
                Switch(checked = power, onCheckedChange = { power = it; toast(if (it) "AC ON" else "AC OFF") })
            }
        }
        Spacer(Modifier.height(16.dp))

        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp, modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                RoundKey(Icons.Filled.Remove, "Lower temperature") { if (temp > 16) { temp--; toast("Temp $temp°C") } }
                Text("$temp°C", fontSize = 44.sp, fontWeight = FontWeight.Bold)
                RoundKey(Icons.Filled.Add, "Raise temperature") { if (temp < 30) { temp++; toast("Temp $temp°C") } }
            }
        }
        Spacer(Modifier.height(16.dp))

        Text("Mode", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Cool", "Fan", "Dry", "Auto").forEach { m ->
                FilterChip(selected = mode == m, onClick = { mode = m; toast("Mode: $m") }, label = { Text(m) })
            }
        }
        Spacer(Modifier.height(16.dp))

        Text("Fan speed", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Low", "Med", "High", "Auto").forEach { f ->
                FilterChip(selected = fan == f, onClick = { fan = f; toast("Fan: $f") }, label = { Text(f) })
            }
        }
    }
}
