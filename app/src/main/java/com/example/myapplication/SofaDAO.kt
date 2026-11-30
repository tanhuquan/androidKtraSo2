package com.example.myapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SofaDAO {
    @Insert()
    suspend fun insert(sofa: Sofa): Long

    @Query("select * from sofa")
    suspend fun getAll(): List<Sofa>
}