package com.example.raithavarta

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TipDao {

    @Insert
    suspend fun insertTip(tip: TipEntity)

    @Query("SELECT * FROM tips WHERE crop = :cropName")
    suspend fun getTips(cropName: String): List<TipEntity>
}