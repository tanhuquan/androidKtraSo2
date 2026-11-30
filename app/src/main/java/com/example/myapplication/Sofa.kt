package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Sofa")
data class Sofa(
    @PrimaryKey var Name: String,
    var Des: String,
    var Price: String,
    var ImageRes: Int = R.drawable.img
)
