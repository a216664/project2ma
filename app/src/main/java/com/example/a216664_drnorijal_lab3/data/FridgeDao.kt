package com.example.a216664_drnorijal_lab3.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FridgeDao {
    @Query("SELECT * FROM fridges ORDER BY id DESC")
    fun getAll(): Flow<List<FridgeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fridge: FridgeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(fridges: List<FridgeEntity>)

    @Query("DELETE FROM fridges WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM fridges")
    suspend fun getCount(): Int
}
