package com.example.a216664_drnorijal_lab3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculationProcessingScreen(
    totalItemsCount: Int,
    totalMealsCount: Int,
    totalCo2Saved: Double,
    totalMethanePrevented: Double,
    totalHubsCount: Int,
    onBackToHome: () -> Unit
) {
    var interactiveKgInput by remember { mutableStateOf("10.0") }
    val parsedKg = interactiveKgInput.toDoubleOrNull() ?: 0.0
    val interactiveCo2Calculated = parsedKg * 2.5
    val interactiveMealsCalculated = (parsedKg * 1.8).toInt()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Calculation & Processing", fontWeight = FontWeight.Bold) }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("⚡ Live Room DB Processing ($totalHubsCount Active Hubs)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Metrics are calculated in real-time from active local Room database state flows whenever items are added or deleted.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            item {
                Text("SDG 12 Environmental Impact", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ImpactStatCard(
                        title = "Surplus Items",
                        value = "$totalItemsCount",
                        unit = "items active",
                        icon = Icons.Default.Inventory,
                        modifier = Modifier.weight(1f)
                    )
                    ImpactStatCard(
                        title = "Meals Served",
                        value = "$totalMealsCount",
                        unit = "meals equiv.",
                        icon = Icons.Default.Restaurant,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ImpactStatCard(
                        title = "CO2 Prevented",
                        value = "%.1f".format(totalCo2Saved),
                        unit = "kg CO2e",
                        icon = Icons.Default.Eco,
                        modifier = Modifier.weight(1f)
                    )
                    ImpactStatCard(
                        title = "Methane Saved",
                        value = "%.1f".format(totalMethanePrevented),
                        unit = "kg CH4",
                        icon = Icons.Default.CloudDone,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("🧮 Interactive Impact Processing Tool", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Enter surplus weight (kg) to calculate environmental impact formula:", style = MaterialTheme.typography.bodySmall)

                        OutlinedTextField(
                            value = interactiveKgInput,
                            onValueChange = { interactiveKgInput = it },
                            label = { Text("Weight of rescued food (kg)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        HorizontalDivider()

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("CO2 Emissions Saved:", style = MaterialTheme.typography.bodyMedium)
                            Text("%.2f kg CO2".format(interactiveCo2Calculated), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Estimated Meals Provided:", style = MaterialTheme.typography.bodyMedium)
                            Text("$interactiveMealsCalculated meals", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = onBackToHome,
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("Return to Active Fridges Feed")
                }
            }
        }
    }
}

@Composable
fun ImpactStatCard(
    title: String,
    value: String,
    unit: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
            Text(unit, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
        }
    }
}
