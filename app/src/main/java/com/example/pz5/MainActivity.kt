package com.example.pz5

import android.os.Bundle
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Message(val author: String, val body: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SportTheme { SportHome() } }
    }
}

@Composable
fun SportHome() {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val tablet = maxWidth >= 600.dp
        val messages = listOf(
            Message("Тренировка", "Силовая тренировка — 45 минут. Ноги, спина и корпус."),
            Message("Кардио", "Интервальный бег — 30 минут. Чередование быстрого и спокойного темпа."),
            Message("Растяжка", "Комплекс на всё тело — 20 минут. Спокойный темп и контроль дыхания.")
        )
        Column(Modifier.padding(horizontal = if (tablet) 48.dp else 16.dp, vertical = 16.dp)) {
            Text("SPORT LIFE", style = MaterialTheme.typography.headlineMedium)
            LazyColumn {
                items(messages) { message ->
                    var expanded by remember { mutableStateOf(false) }
                    val color by animateColorAsState(if (expanded) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant, label = "card")
                    Surface(
                        color = color,
                        modifier = Modifier
                            .padding(vertical = 6.dp)
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                            .animateContentSize(),
                        shape = MaterialTheme.shapes.medium,
                        tonalElevation = 2.dp
                    ) {
                        Row(Modifier.padding(12.dp)) {
                            Image(painterResource(R.drawable.logo), "Sport", Modifier.size(44.dp))
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                            Text(message.author, color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleMedium)
                            Text(message.body, maxLines = if (expanded) Int.MAX_VALUE else 1)
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun SportTheme(content: @Composable () -> Unit) {
 MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme(), content = content)
}
@Preview(widthDp = 360, heightDp = 760)
@Preview(widthDp = 800, heightDp = 1000)
@Preview(uiMode = 32, widthDp = 360, heightDp = 760)
@Composable
fun PreviewSport() { SportTheme { SportHome() } }
