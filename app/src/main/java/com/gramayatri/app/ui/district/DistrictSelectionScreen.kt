package com.gramayatri.app.ui.district

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun DistrictSelectionScreen(
    onDistrictSelected: () -> Unit,
    viewModel: DistrictViewModel = hiltViewModel()
) {
    val districts = listOf("Bengaluru Rural", "Tumakuru")

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Text("Where are you?", style = MaterialTheme.typography.headlineLarge)
        Text("Select your district to continue", style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(48.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(districts) { district ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            viewModel.selectDistrict(district)
                            onDistrictSelected()
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                        Text(district, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}
