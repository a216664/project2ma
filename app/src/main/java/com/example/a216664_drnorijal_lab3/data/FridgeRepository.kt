package com.example.a216664_drnorijal_lab3.data

import kotlinx.coroutines.flow.Flow

class FridgeRepository(private val fridgeDao: FridgeDao) {
    val allFridges: Flow<List<FridgeEntity>> = fridgeDao.getAll()

    suspend fun insertFridge(fridge: FridgeEntity) {
        fridgeDao.insert(fridge)
    }

    suspend fun deleteFridge(id: Int) {
        fridgeDao.deleteById(id)
    }

    suspend fun prepopulateIfEmpty(initialEntities: List<FridgeEntity>) {
        if (fridgeDao.getCount() == 0) {
            fridgeDao.insertAll(initialEntities)
        }
    }
}
