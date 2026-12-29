package com.example.a216664_drnorijal_lab3.model

import androidx.annotation.DrawableRes

data class FridgeItemData(
    val id: Int,
    val name: String,
    val category: String = "General Surplus",
    val status: String,
    val address: String,
    val availableItems: List<String>,
    val operatingHours: String,
    val distance: String,
    @param:DrawableRes val imageRes: Int = android.R.drawable.ic_menu_camera
)
