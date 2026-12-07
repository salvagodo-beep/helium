package com.example.helium

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class ConnectedPeer(
    val id: String,
    val deviceName: String,
    val status: String,
    val signalStrength: Int
)

private val connectedPeers = listOf(
    ConnectedPeer("1", "Helium-Node-Gamma", "Transfiriendo", -45),
    ConnectedPeer("2", "Helium-Node-Delta", "Estable", -58),
    ConnectedPeer("3", "Helium-Node-Alpha", "Conectando", -65)
)

@Composable
fun NetworkScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {

        item {
            Column(
                modifier = Modifier.padding(
                    start = 24.dp,
                    end = 24.dp,
                    top = 24.dp
                )
            ) {
                Text(
                    text = "Estado de la Red",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Cobertura Fuerte | 5 dispositivos detectados",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(Modifier.height(16.dp))
        }

        item {
            AnimatedRadar()

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Pares Conectados (${connectedPeers.size})",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(Modifier.height(8.dp))
        }

        items(connectedPeers) { peer ->
            PeerListItem(peer)
        }
    }
}


@Composable
fun AnimatedRadar() {

    val primaryColor = MaterialTheme.colorScheme.primary

    val transition = rememberInfiniteTransition()

    val pulse = transition.animateFloat(
        initialValue = 0.1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000),
            repeatMode = RepeatMode.Restart
        )
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp),
        contentAlignment = Alignment.Center
    ) {

        Canvas(
            modifier = Modifier
                .size(300.dp)
        ) {

            val radius = size.minDimension / 2f

            val center = Offset(
                size.width / 2f,
                size.height / 2f
            )

            // Circulos del radar
            repeat(3) { index ->

                drawCircle(
                    color = primaryColor.copy(alpha = 0.2f),
                    radius = radius * (index + 1) / 3f,
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )
            }

            // Onda animada
            drawCircle(
                color = primaryColor.copy(
                    alpha = 1f - pulse.value
                ),
                radius = radius * pulse.value,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )

            // Dispositivo central
            drawCircle(
                color = primaryColor,
                radius = 8.dp.toPx(),
                center = center
            )

            // Cinco dispositivos detectados
            val positions = listOf(
                Offset(0.75f, 0.25f),
                Offset(0.25f, 0.40f),
                Offset(0.70f, 0.75f),
                Offset(0.35f, 0.80f),
                Offset(0.85f, 0.55f)
            )

            positions.forEach { position ->

                drawCircle(
                    color = Color(0xFF00BFA5),
                    radius = 6.dp.toPx(),
                    center = Offset(
                        size.width * position.x,
                        size.height * position.y
                    )
                )
            }
        }
    }
}


@Composable
fun PeerListItem(peer: ConnectedPeer) {

    val statusColor = when (peer.status) {
        "Estable" -> Color(0xFF00A878)
        "Transfiriendo" -> MaterialTheme.colorScheme.primary
        else -> Color(0xFFFF9800)
    }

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
                .background(statusColor.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "●",
                color = statusColor
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = peer.deviceName,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Señal: ${peer.signalStrength} dBm",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Text(
            text = peer.status,
            color = statusColor,
            fontWeight = FontWeight.Medium
        )
    }
}
