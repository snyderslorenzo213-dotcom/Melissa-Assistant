package com.melissa.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MelissaScreen()
            }
        }
    }
}

data class ChatMessage(val text: String, val isUser: Boolean)

@Composable
fun MelissaScreen() {
    var input by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage(
                    "Goeie dag! Hi, I’m Melissa. I’m ready to help in English or Afrikaans/Kaaps. I don’t have an AI model connected yet, but this demo is fully under your control.",
                    false
                )
            )
        )
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Melissa", style = MaterialTheme.typography.headlineMedium)
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            message.text,
                            modifier = Modifier.padding(12.dp),
                            color = if (message.isUser) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Message Melissa") }
                )
                Button(
                    enabled = input.isNotBlank(),
                    onClick = {
                        val text = input.trim()
                        messages = messages + ChatMessage(text, true)
                        messages = messages + ChatMessage(
                            "Ek het dit received, but no AI provider is connected yet. No reminder, app or message action was performed.",
                            false
                        )
                        input = ""
                    }
                ) { Text("Send") }
            }
            Text(
                "Offline demo • No account • No cloud API • No action has been performed",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
