
package com.example.helium

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class ActivityEntry(
    val appName: String,
    val description: String,
    val dataSize: String,
    val date: String,
    val completed: Boolean
)

private val activityEntries = listOf(
    ActivityEntry(
        "Google Chrome",
        "Actualización compartida",
        "124 MB",
        "Hoy · 14:30",
        true
    ),
    ActivityEntry(
        "WhatsApp",
        "Actualización compartida",
        "88 MB",
        "Hoy · 12:15",
        true
    ),
    ActivityEntry(
        "Spotify",
        "Actualización compartida",
        "96 MB",
        "Ayer · 19:45",
        true
    ),
    ActivityEntry(
        "Google Maps",
        "Transferencia recibida",
        "45 MB",
        "Ayer · 16:20",
        true
    ),
    ActivityEntry(
        "Telegram",
        "Transferencia recibida",
        "32 MB",
        "Ayer · 10:10",
        true
    )
)

@Composable
fun ActivityScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = 24.dp,
            bottom = 24.dp
        )
    ) {

        item {

            Text(
                text = "Actividad",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Resumen de tus transferencias",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(24.dp))
        }

        item {

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                SummaryCard(
                    modifier = Modifier.weight(1f),
                    title = "Datos ahorrados",
                    value = "1.72 GB"
                )

                SummaryCard(
                    modifier = Modifier.weight(1f),
                    title = "Transferencias",
                    value = "12"
                )
            }

            Spacer(Modifier.height(28.dp))
        }

        item {

            Text(
                text = "Historial reciente",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))
        }

        items(activityEntries) { entry ->
            ActivityListItem(entry)
        }
    }
}

@Composable
fun SummaryCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String
) {

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ActivityListItem(entry: ActivityEntry) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Color(0xFF00A878).copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "✓",
                color = Color(0xFF00A878),
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = entry.appName,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = entry.description,
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = entry.date,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {

            Text(
                text = entry.dataSize,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = if (entry.completed) "Completado" else "Pendiente",
                color = if (entry.completed) {
                    Color(0xFF00A878)
                } else {
                    Color(0xFFFF9800)
                },
                style = MaterialTheme.typography.labelSmall
            )
        }
    }

    HorizontalDivider()
}
