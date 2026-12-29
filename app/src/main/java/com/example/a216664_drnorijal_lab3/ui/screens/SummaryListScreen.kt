package com.example.a216664_drnorijal_lab3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216664_drnorijal_lab3.model.FridgeItemData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryListScreen(
    fridges: List<FridgeItemData>,
    totalItemsCount: Int,
    onItemClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    onDeleteFridge: (Int) -> Unit
) {
    var fridgeToDelete by remember { mutableStateOf<FridgeItemData?>(null) }

    if (fridgeToDelete != null) {
        AlertDialog(
            onDismissRequest = { fridgeToDelete = null },
            title = { Text("Delete Active Hub", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to delete '${fridgeToDelete?.name}'?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        fridgeToDelete?.id?.let { onDeleteFridge(it) }
                        fridgeToDelete = null
                    }
                ) {
                    Text("Delete Hub", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { fridgeToDelete = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Summary List & Inventory", fontWeight = FontWeight.Bold) }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Item")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Total Registered Hubs", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            Text("${fridges.size} Active Fridges", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        }
                        Badge(containerColor = MaterialTheme.colorScheme.primary) {
                            Text("$totalItemsCount Food Packs", modifier = Modifier.padding(6.dp))
                        }
                    }
                }
            }

            item {
                Text("Complete Inventory Breakdown", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            items(fridges, key = { it.id }) { fridge ->
                OutlinedCard(
                    onClick = { onItemClick(fridge.id) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(fridge.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                SuggestionChip(
                                    onClick = { onItemClick(fridge.id) },
                                    label = { Text(fridge.status, fontSize = 11.sp) }
                                )
                                IconButton(onClick = { fridgeToDelete = fridge }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete Hub", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                        Text("📍 ${fridge.address}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Items: " + fridge.availableItems.joinToString(", "), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
    }
}
