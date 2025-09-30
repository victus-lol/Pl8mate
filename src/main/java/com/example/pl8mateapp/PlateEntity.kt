package com.example.pl8mateapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class PlateEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val plate: String
)