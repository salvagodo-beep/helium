package com.example.helium

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {

    var selectedScreen by remember {
        mutableIntStateOf(0)
    }

    val screens = listOf(
        "Inicio",
        "Red",
        "Actividad",
        "Ajustes"
    )

    val icons = listOf("⌂", "◎", "↻", "⚙")

    MaterialTheme {

        Scaffold(
            bottomBar = {

                NavigationBar {

                    screens.forEachIndexed { index, screen ->

                        NavigationBarItem(
                            selected = selectedScreen == index,
                            onClick = {
                                selectedScreen = index
                            },
                            icon = {
                                Text(icons[index])
                            },
                            label = {
                                Text(screen)
                            }
                        )
                    }
                }
            }

        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {

                when (selectedScreen) {

                    0 -> HomeScreen()

                    1 -> NetworkScreen()

                    2 -> ActivityScreen()

                    3 -> SettingsScreen()

                }
            }
        }
    }
}
