package com.example.myapplication

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Sofa::class], version = 2)
abstract class SofaDB : RoomDatabase() {
    abstract fun sofaDao(): SofaDAO
}