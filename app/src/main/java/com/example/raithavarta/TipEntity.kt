package com.example.raithavarta

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tips")
data class TipEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val crop: String,
    val emoji: String,
    val english: String,
    val kannada: String
)