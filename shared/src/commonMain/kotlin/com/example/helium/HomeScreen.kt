package com.example.helium

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class AppUpdateInfo(
    val appName: String,
    val totalSize: String,
    val progress: Float,
    val criticalProgress: Float
)

private val updates = listOf(
    AppUpdateInfo("Google Chrome", "124 MB", 0.75f, 1.0f),
    AppUpdateInfo("WhatsApp Messenger", "88 MB", 0.40f, 0.60f),
    AppUpdateInfo("Spotify", "96 MB", 0.25f, 0.30f)
)

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(vertical = 24.dp)
    ) {

        // Cabecera
        Column(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Hola, usuario",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )

            Text(
                text = "Bienvenido a Helium",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(24.dp))

        // Tarjeta de ahorro total
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF536DFE),
                                Color(0xFF00BFA5)
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "AHORRO TOTAL",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "1.72 GB",
                        color = Color.White,
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = { },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF536DFE)
                        )
                    ) {
                        Text("Ver detalles")
                    }
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        // Gráfico de ahorro
        Column(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Ahorro últimos 7 días",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(16.dp))

            val values = listOf(
                0.35f, 0.60f, 0.45f, 0.85f,
                0.55f, 0.75f, 0.95f
            )

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            ) {
                val spacing = 8.dp.toPx()
                val barWidth =
                    (size.width - spacing * 6) / 7

                values.forEachIndexed { index, value ->

                    val x = index * (barWidth + spacing)

                    drawRoundRect(
                        color = Color.LightGray.copy(alpha = 0.3f),
                        topLeft = Offset(x, 0f),
                        size = Size(barWidth, size.height),
                        cornerRadius = CornerRadius(12f)
                    )

                    drawRoundRect(
                        color = Color(0xFF536DFE),
                        topLeft = Offset(
                            x,
                            size.height * (1f - value)
                        ),
                        size = Size(
                            barWidth,
                            size.height * value
                        ),
                        cornerRadius = CornerRadius(12f)
                    )
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        // Estado de red y dispositivos
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatusInfoCard(
                modifier = Modifier.weight(1f),
                label = "Estado de Red",
                value = "Red Estable"
            )

            StatusInfoCard(
                modifier = Modifier.weight(1f),
                label = "Pares Activos",
                value = "3"
            )
        }

        Spacer(Modifier.height(28.dp))

        Text(
            text = "Actualizaciones Activas",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(Modifier.height(12.dp))

        updates.forEach { update ->
            UpdateListItem(update)
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun StatusInfoCard(
    modifier: Modifier = Modifier,
    label: String,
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
                text = label,
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun UpdateListItem(update: AppUpdateInfo) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "↓",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = update.appName,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = update.totalSize,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(update.progress)
                        .fillMaxHeight()
                        .background(MaterialTheme.colorScheme.primary)
                )
            }

            Text(
                text = "Crítico: ${(update.criticalProgress * 100).toInt()}%",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(Modifier.width(12.dp))

        Text(
            text = "${(update.progress * 100).toInt()}%",
            fontWeight = FontWeight.Bold
        )
    }
}
