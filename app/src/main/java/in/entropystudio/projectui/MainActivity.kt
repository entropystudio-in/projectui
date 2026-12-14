package in.entropystudio.projectui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectUiTheme {
                ProjectUiHome()
            }
        }
    }
}

private val Ink = Color(0xFF10131B)
private val Panel = Color(0xCC242B3A)
private val PanelBright = Color(0xE6333B4B)
private val Accent = Color(0xFFB9D6FF)
private val Muted = Color(0xFFB5BDCC)

@Composable
private fun ProjectUiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Ink,
            surface = Panel,
            primary = Accent,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}

@Composable
private fun ProjectUiHome() {
    var controlCentreOpen by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF202C42), Color(0xFF111722), Ink)
                )
            )
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val wide = maxWidth >= 700.dp
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(horizontal = if (wide) 36.dp else 22.dp, vertical = 22.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("PROJECT UI", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
                            Text("Good evening", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Medium)
                        }
                        Surface(
                            color = Panel,
                            shape = CircleShape,
                            modifier = Modifier
                                .size(44.dp)
                                .clickable { controlCentreOpen = true }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("☼", color = Accent, fontSize = 23.sp)
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("12:28", color = Color.White, fontSize = if (wide) 76.sp else 64.sp, fontWeight = FontWeight.Light)
                        Text("MONDAY  ·  DECEMBER 15", color = Muted, fontSize = 12.sp, letterSpacing = 1.6.sp)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        GlassCard("WEATHER", "A calm day", "Weather provider not connected", Modifier.weight(1f))
                        if (wide) {
                            GlassCard("UP NEXT", "Your day", "Calendar integration coming later", Modifier.weight(1f))
                            GlassCard("DEVICE", "All systems ready", "Local-first · low background activity", Modifier.weight(1f))
                        }
                    }
                    if (!wide) {
                        GlassCard("UP NEXT", "Your day", "Calendar integration coming later", Modifier.fillMaxWidth())
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf("Phone", "Browser", "Photos", "Apps").forEachIndexed { index, label ->
                        Surface(
                            color = if (index == 3) PanelBright else Panel,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .padding(horizontal = 5.dp)
                                .size(width = 66.dp, height = 62.dp)
                                .clickable { if (label == "Apps") controlCentreOpen = true }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = listOf("☎", "◎", "▧", "•••")[index],
                                    color = Color.White,
                                    fontSize = 23.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = controlCentreOpen,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            ControlCentre(onClose = { controlCentreOpen = false })
        }
    }
}

@Composable
private fun GlassCard(
    eyebrow: String,
    title: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.height(142.dp),
        color = Panel,
        shape = RoundedCornerShape(26.dp),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(eyebrow, color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                Text(detail, color = Muted, fontSize = 11.sp, lineHeight = 15.sp)
            }
        }
    }
}

@Composable
private fun ControlCentre(onClose: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE610131B))
            .clickable(onClick = onClose)
            .padding(18.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        Surface(
            color = PanelBright,
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = false) {}
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Control Centre", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                    Text("Close", color = Accent, modifier = Modifier.clickable(onClick = onClose))
                }
                Text("Quick controls are a visual prototype. Device settings will be connected through supported Android APIs.", color = Muted, fontSize = 13.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ControlTile("Wi-Fi", "Settings shortcut", Modifier.weight(1f))
                    ControlTile("Bluetooth", "Settings shortcut", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ControlTile("Do Not Disturb", "Settings shortcut", Modifier.weight(1f))
                    ControlTile("Display", "Settings shortcut", Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ControlTile(title: String, detail: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Panel,
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Medium)
            Text(detail, color = Muted, fontSize = 10.sp)
        }
    }
}
