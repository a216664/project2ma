package com.example.a216664_drnorijal_lab3.data

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.a216664_drnorijal_lab3.model.FridgeItemData

@Entity(tableName = "fridges")
data class FridgeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String = "General Surplus",
    val status: String,
    val address: String,
    val availableItemsStr: String,
    val operatingHours: String,
    val distance: String,
    @DrawableRes val imageRes: Int = android.R.drawable.ic_menu_camera
)

fun FridgeEntity.toFridgeItemData(): FridgeItemData {
    val itemsList = availableItemsStr.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    return FridgeItemData(
        id = id,
        name = name,
        category = category,
        status = status,
        address = address,
        availableItems = itemsList.ifEmpty { listOf("Surplus Food Pack") },
        operatingHours = operatingHours,
        distance = distance,
        imageRes = imageRes
    )
}

fun FridgeItemData.toFridgeEntity(): FridgeEntity {
    return FridgeEntity(
        id = id,
        name = name,
        category = category,
        status = status,
        address = address,
        availableItemsStr = availableItems.joinToString(", "),
        operatingHours = operatingHours,
        distance = distance,
        imageRes = imageRes
    )
}
