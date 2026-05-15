package com.gramayatri.app.ui.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.gramayatri.app.ui.map.MapScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onLogout: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Home", "Map", "Routes", "Tracking", "Feed", "Fare", "Profile")
    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.Place,
        Icons.AutoMirrored.Filled.List,
        Icons.Default.DirectionsBus,
        Icons.Default.Notifications,
        Icons.Default.AccountBalanceWallet,
        Icons.Default.Person
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, title ->
                    if (index < 4 || index >= 4) { // Show all tabs or filter based on role/space
                        NavigationBarItem(
                            icon = { Icon(icons[index], contentDescription = title) },
                            label = { Text(title, maxLines = 1) },
                            selected = selectedTab == index,
                            onClick = { selectedTab = index }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Surface(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> HomeTab(viewModel)
                1 -> MapScreen()
                2 -> RoutesTab(viewModel)
                3 -> TrackingTab(viewModel)
                4 -> FeedTab(viewModel)
                5 -> FareTab(viewModel)
                6 -> ProfileTab(viewModel, onLogout)
            }
        }
    }
}
