package com.example.pl8mateapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlateDao {
    @Query("SELECT * FROM PlateEntity ORDER BY id DESC")
    fun getAll(): List<PlateEntity>

    @Insert
    fun insert(vararg plate: PlateEntity)
}