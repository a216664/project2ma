package com.example.a216664_drnorijal_lab3.ui.screens

import androidx.compose.foundation.layout.*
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDonationScreen(
    onAddSubmit: (String, String, String, String) -> Unit,
    onAddAnotherSubmit: (String, String, String, String) -> Unit,
    onNavigateToHome: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Fresh Produce & Bakery") }
    var location by remember { mutableStateOf("") }
    var items by remember { mutableStateOf("") }

    var recentlyAddedTitle by remember { mutableStateOf<String?>(null) }

    val categories = listOf("Fresh Produce & Bakery", "Pantry Staples", "Cooked Meals & Beverages", "Dairy & Packaged")
    var expandedCategoryDropdown by remember { mutableStateOf(false) }

    val isFormValid = title.isNotBlank() && location.isNotBlank() && items.isNotBlank()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Log New Surplus Food", fontWeight = FontWeight.Bold) }) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Add food items to share with your community. This updates shared ViewModel state across screens.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.outline)

            recentlyAddedTitle?.let { addedName ->
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Hub '$addedName' added! Add another below or return to feed.",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        TextButton(onClick = onNavigateToHome) {
                            Text("View Feed", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Fridge / Location Name *") },
                placeholder = { Text("e.g. Community Center Kiosk") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expandedCategoryDropdown,
                onExpandedChange = { expandedCategoryDropdown = !expandedCategoryDropdown },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = category,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Food Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCategoryDropdown) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedCategoryDropdown,
                    onDismissRequest = { expandedCategoryDropdown = false }
                ) {
                    categories.forEach { cat ->
                        DropdownMenuItem(
                            text = { Text(cat) },
                            onClick = {
                                category = cat
                                expandedCategoryDropdown = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Address / Location *") },
                placeholder = { Text("e.g. Jalan University, Melaka") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = items,
                onValueChange = { items = it },
                label = { Text("Available Food Items (comma-separated) *") },
                placeholder = { Text("e.g. Apples, White Bread, Canned Soup") },
                modifier = Modifier.fillMaxWidth().height(100.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val currentTitle = title.trim()
                        onAddAnotherSubmit(currentTitle, category, location.trim(), items.trim())
                        recentlyAddedTitle = currentTitle
                        title = ""
                        location = ""
                        items = ""
                    },
                    enabled = isFormValid,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add & Insert More", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { onAddSubmit(title.trim(), category, location.trim(), items.trim()) },
                    enabled = isFormValid,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Submit & Go Home", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
