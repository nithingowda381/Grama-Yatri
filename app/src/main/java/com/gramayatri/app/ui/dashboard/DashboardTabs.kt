package com.gramayatri.app.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeTab(viewModel: DashboardViewModel) {
    val userProfile by viewModel.userProfile.collectAsState()
    val liveTracking by viewModel.liveTracking.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Welcome, ${userProfile?.fullName ?: "Guest"}", style = MaterialTheme.typography.headlineMedium)
        Text("${userProfile?.district ?: "Loading..."} | ${userProfile?.role}", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Live Summary", style = MaterialTheme.typography.titleMedium)
                Text("${liveTracking.size} buses active in your district", style = MaterialTheme.typography.bodyLarge)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text("Quick Actions", style = MaterialTheme.typography.titleLarge)
        // Add more quick action cards here
    }
}

@Composable
fun RoutesTab(viewModel: DashboardViewModel) {
    val routes by viewModel.routes.collectAsState()

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Available Routes", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(routes) { route ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Route ${route.number}: ${route.name}", fontWeight = FontWeight.Bold)
                    Text("Type: ${route.busType}")
                }
            }
        }
    }
}

@Composable
fun TrackingTab(viewModel: DashboardViewModel) {
    val userProfile by viewModel.userProfile.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current
    var isTracking by remember { mutableStateOf(false) } // This should ideally be synced with service state
    
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Real-time Tracking", style = MaterialTheme.typography.headlineSmall)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        if (userProfile?.role == "Driver") {
            Button(onClick = { 
                if (isTracking) {
                    viewModel.stopTracking(context)
                } else {
                    viewModel.startTracking(context)
                }
                isTracking = !isTracking
            }) {
                Text(if (isTracking) "Stop Trip Tracking" else "Start Trip Tracking")
            }
        } else {
            Button(onClick = { viewModel.sendPing("current_stop_id") }) {
                Text("Ping Bus Here")
            }
        }
    }
}

@Composable
fun FeedTab(viewModel: DashboardViewModel) {
    val feed by viewModel.feed.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Text("Community Feed", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(feed) { post ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(post.userName, fontWeight = FontWeight.Bold)
                        Text(post.message)
                        Text(post.routeName, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        
        FloatingActionButton(
            onClick = { showDialog = true },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, "Add Post")
        }
    }
}

@Composable
fun FareTab(viewModel: DashboardViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Fare Calculator", style = MaterialTheme.typography.headlineSmall)
        // Implement fare inputs and logic here
    }
}

@Composable
fun ProfileTab(viewModel: DashboardViewModel, onLogout: () -> Unit) {
    val userProfile by viewModel.userProfile.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(32.dp))
        Text(userProfile?.fullName ?: "User Name", style = MaterialTheme.typography.headlineMedium)
        Text(userProfile?.email ?: "Email", style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = { viewModel.logout(onLogout) }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
            Text("Logout")
        }
    }
}
