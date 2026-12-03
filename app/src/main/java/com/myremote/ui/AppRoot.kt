package com.myremote.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.myremote.model.CATEGORIES

@Composable
fun AppRoot() {
    var currentId by rememberSaveable { mutableStateOf<String?>(null) }

    MyRemoteTheme(AppSettings.theme) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp),
            ) {
                val current = CATEGORIES.firstOrNull { it.id == currentId }
                Header(
                    title = current?.title ?: "My Remote",
                    showBack = current != null,
                    onBack = { currentId = null },
                    onToggleTheme = {
                        AppSettings.theme = when (AppSettings.theme) {
                            ThemeMode.SYSTEM -> ThemeMode.LIGHT
                            ThemeMode.LIGHT -> ThemeMode.DARK
                            ThemeMode.DARK -> ThemeMode.SYSTEM
                        }
                    },
                )
                if (current == null) {
                    HomeGrid(onOpen = { currentId = it })
                } else {
                    when (current.id) {
                        "tv" -> RemoteTvScreen()
                        "tvapps" -> TvShortcutsScreen()
                        "ac" -> AcScreen()
                        "rgb" -> RgbScreen()
                        "scenes" -> ScenesScreen()
                        "schedules" -> SchedulesScreen()
                        "rooms" -> RoomsScreen()
                        "anywhere" -> AnywhereScreen()
                        "themes" -> ThemesScreen()
                        "extras" -> ExtrasScreen()
                        else -> CategoryScreen(current)
                    }
                }
            }
        }
    }
}

@Composable
private fun Header(
    title: String,
    showBack: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (showBack) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.width(4.dp))
        }
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        IconButton(onClick = onToggleTheme) {
            val icon = if (AppSettings.theme == ThemeMode.DARK) Icons.Filled.LightMode else Icons.Filled.DarkMode
            Icon(icon, contentDescription = "Change theme")
        }
    }
}
