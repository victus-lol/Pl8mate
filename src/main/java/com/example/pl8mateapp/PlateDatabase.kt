package com.example.pl8mateapp

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [PlateEntity::class], version = 1)
abstract class PlateDatabase : RoomDatabase() {
    abstract fun plateDao(): PlateDao
}