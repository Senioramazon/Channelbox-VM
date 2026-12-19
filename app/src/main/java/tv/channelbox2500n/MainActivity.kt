package tv.channelbox2500n

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SkyBlue = Color(0xFF0755A5)
private val DeepBlue = Color(0xFF031C4B)
private val Panel = Color(0xFFE7E9ED)
private val Ink = Color(0xFF12233D)

data class JavaGame(val uri: Uri, val name: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ChannelboxHome(
                    onImport = { uri ->
                        contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    },
                    onLaunch = { uri ->
                        val view = Intent(Intent.ACTION_VIEW).apply {
                            setDataAndType(uri, "application/java-archive")
                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        runCatching { startActivity(Intent.createChooser(view, "Abrir juego Java ME")) }
                    }
                )
            }
        }
    }
}

@Composable
private fun ChannelboxHome(onImport: (Uri) -> Unit, onLaunch: (Uri) -> Unit) {
    val games = remember { mutableStateListOf<JavaGame>() }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching { onImport(uri) }
            val label = uri.lastPathSegment?.substringAfterLast('/') ?: "Juego Java ME"
            if (games.none { it.uri == uri }) games.add(JavaGame(uri, label))
        }
    }
    Row(
        Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF0C65B7), DeepBlue))).padding(28.dp),
        horizontalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        Column(Modifier.weight(0.34f).fillMaxHeight()) {
            Text("CHANNELBOX", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
            Text("2500N  •  DIGITAL TV", color = Color(0xFFB9D9FF), fontSize = 13.sp)
            Spacer(Modifier.height(34.dp))
            listOf("TV GUIDE", "LIVE TV", "RECORDINGS", "MOVIES & SHOWS", "INTERACTIVE GAMES", "SETTINGS")
                .forEach { item ->
                    val selected = item == "INTERACTIVE GAMES"
                    Box(
                        Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            .background(if (selected) Color(0xFFFFD43B) else Color(0x332B8AD8), RoundedCornerShape(5.dp))
                            .border(1.dp, if (selected) Color.White else Color(0x446DB7F1), RoundedCornerShape(5.dp))
                            .focusable().padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        Text(item, color = if (selected) Ink else Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                }
            Spacer(Modifier.weight(1f))
            Text("RED  TV     GREEN  GAMES     BLUE  OPTIONS", color = Color(0xFFB9D9FF), fontSize = 10.sp)
        }
        Column(
            Modifier.weight(0.66f).fillMaxHeight().background(Panel, RoundedCornerShape(8.dp)).padding(22.dp)
        ) {
            Text("INTERACTIVE GAMES", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Black)
            Text("JAVA ME LIBRARY  •  .JAR / .JAD", color = SkyBlue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(18.dp))
            Box(
                Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(6.dp))
                    .border(1.dp, Color(0xFFB8C5D3), RoundedCornerShape(6.dp))
                    .clickable { picker.launch(arrayOf("*/*")) }.focusable().padding(18.dp),
                contentAlignment = Alignment.CenterStart
            ) { Text("+  IMPORT JAVA GAME", color = SkyBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp) }
            Spacer(Modifier.height(16.dp))
            if (games.isEmpty()) {
                Text("Your games will appear here.", color = Color(0xFF58677A), fontSize = 15.sp)
                Text("Import a .JAR or .JAD file from local storage.", color = Color(0xFF58677A), fontSize = 12.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(games) { game ->
                        Row(
                            Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(5.dp))
                                .focusable().clickable { onLaunch(game.uri) }.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("JAVA", color = SkyBlue, fontWeight = FontWeight.Black)
                            Spacer(Modifier.width(14.dp))
                            Text(game.name, color = Ink, modifier = Modifier.weight(1f))
                            Text("OPEN  ›", color = SkyBlue, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Text("Prototype 0.1  •  J2ME playback requires a compatible emulator app", color = Color(0xFF58677A), fontSize = 10.sp)
        }
    }
}
