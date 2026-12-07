package com.example.myapplication

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface SofaDAO {
    @Insert()
    suspend fun insert(sofa: Sofa): Long

    @Query("select * from sofa")
    suspend fun getAll(): List<Sofa>

    @Delete()
    suspend fun delete(sofa: Sofa)

    @Update()
    suspend fun update(sofa: Sofa)
}