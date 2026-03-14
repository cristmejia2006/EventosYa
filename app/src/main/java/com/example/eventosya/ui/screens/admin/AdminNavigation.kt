package com.example.eventosya.ui.screens.admin

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminNavigationContainer(
    onLogout: () -> Unit
) {
    var selectedItem by remember { mutableIntStateOf(0) }
    var showCreateEvent by remember { mutableStateOf(false) }
    
    val items = listOf("Eventos", "Tickets", "Perfil")
    val icons = listOf(Icons.Default.Event, Icons.Default.ConfirmationNumber, Icons.Default.Person)

    if (showCreateEvent) {
        CreateEventScreen(onBack = { showCreateEvent = false })
    } else {
        BoxWithConstraints {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                bottomBar = {
                    if (!useRail) {
                        NavigationBar {
                            items.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    icon = { Icon(icons[index], contentDescription = item) },
                                    label = { Text(item) },
                                    selected = selectedItem == index,
                                    onClick = { selectedItem = index }
                                )
                            }
                        }
                    }
                }
            ) { paddingValues ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    if (useRail) {
                        NavigationRail(
                            modifier = Modifier.padding(top = 8.dp)
                        ) {
                            items.forEachIndexed { index, item ->
                                NavigationRailItem(
                                    icon = { Icon(icons[index], contentDescription = item) },
                                    label = { Text(item) },
                                    selected = selectedItem == index,
                                    onClick = { selectedItem = index }
                                )
                            }
                        }
                    }

                    Surface(modifier = Modifier.weight(1f)) {
                        when (selectedItem) {
                            0 -> AdminHomeScreen(onAddEvent = { showCreateEvent = true })
                            1 -> AdminTicketsScreen()
                            2 -> AdminProfileScreen(onLogout = onLogout)
                        }
                    }
                }
            }
        }
    }
}
