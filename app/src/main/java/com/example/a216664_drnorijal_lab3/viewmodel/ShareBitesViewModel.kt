package com.example.a216664_drnorijal_lab3.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a216664_drnorijal_lab3.data.AppDatabase
import com.example.a216664_drnorijal_lab3.data.FridgeEntity
import com.example.a216664_drnorijal_lab3.data.FridgeRepository
import com.example.a216664_drnorijal_lab3.data.toFridgeItemData
import com.example.a216664_drnorijal_lab3.model.FridgeItemData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ShareBitesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FridgeRepository

    init {
        val dao = AppDatabase.getInstance(application).fridgeDao()
        repository = FridgeRepository(dao)

        viewModelScope.launch {
            repository.prepopulateIfEmpty(
                listOf(
                    FridgeEntity(
                        id = 1,
                        name = "Central Market Fridge",
                        category = "Fresh Produce & Bakery",
                        status = "12 meals left",
                        address = "Jalan Hang Tuah, 75300 Melaka",
                        availableItemsStr = "Fresh Bread, Canned Milk, Organic Vegetables",
                        operatingHours = "8:00 AM - 10:00 PM",
                        distance = "0.8 km away",
                        imageRes = android.R.drawable.ic_menu_camera
                    ),
                    FridgeEntity(
                        id = 2,
                        name = "Bandar Melaka Hub",
                        category = "Pantry Staples",
                        status = "5 meals left",
                        address = "Jalan Merdeka, 75000 Melaka",
                        availableItemsStr = "Packaged Rice, Mineral Water, Assorted Pastries",
                        operatingHours = "24 Hours",
                        distance = "1.5 km away",
                        imageRes = android.R.drawable.ic_menu_gallery
                    ),
                    FridgeEntity(
                        id = 3,
                        name = "Bukit Beruang Food Bank",
                        category = "Cooked Meals & Beverages",
                        status = "18 meals left",
                        address = "Jalan Hang Tuah Jaya, 75450 Melaka",
                        availableItemsStr = "Nasi Lemak Packs, Fruit Juice, Biscuits",
                        operatingHours = "9:00 AM - 8:00 PM",
                        distance = "2.3 km away",
                        imageRes = android.R.drawable.ic_menu_compass
                    )
                )
            )
        }
    }

    val fridges: StateFlow<List<FridgeItemData>> = repository.allFridges
        .map { entities -> entities.map { it.toFridgeItemData() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val filteredFridges: StateFlow<List<FridgeItemData>> = combine(fridges, _searchQuery, _selectedCategory) { list, query, category ->
        list.filter { item ->
            (category == "All" || item.category.contains(category, ignoreCase = true)) &&
                    (query.isEmpty() || item.name.contains(query, ignoreCase = true) || item.address.contains(query, ignoreCase = true))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalAvailableFoodItems: StateFlow<Int> = fridges.map { list ->
        list.sumOf { it.availableItems.size }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalMealsCount: StateFlow<Int> = totalAvailableFoodItems.map { items ->
        items * 3
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val calculatedCo2SavedKg: StateFlow<Double> = totalAvailableFoodItems.map { totalItems ->
        totalItems * 2.5
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedMethanePreventedKg: StateFlow<Double> = totalAvailableFoodItems.map { totalItems ->
        totalItems * 0.8
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    fun addDonation(name: String, category: String, address: String, foodItemsStr: String) {
        viewModelScope.launch {
            val parsedItems = foodItemsStr.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            val itemsCount = if (parsedItems.isNotEmpty()) parsedItems.size else 1
            val newEntity = FridgeEntity(
                id = 0,
                name = name,
                category = category.ifBlank { "General Surplus" },
                status = "${itemsCount * 3} meals left",
                address = address,
                availableItemsStr = if (parsedItems.isNotEmpty()) foodItemsStr else "Surplus Food Pack",
                operatingHours = "24 Hours",
                distance = "0.1 km away",
                imageRes = android.R.drawable.ic_menu_add
            )
            repository.insertFridge(newEntity)
        }
    }

    fun deleteFridge(id: Int) {
        viewModelScope.launch {
            repository.deleteFridge(id)
        }
    }
}
