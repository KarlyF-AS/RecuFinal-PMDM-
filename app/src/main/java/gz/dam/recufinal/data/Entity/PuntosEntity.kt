package com.example.iniciosimondice.data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "puntos")
data class PuntosEntity(
    @PrimaryKey val id: Int = 1,
    val maxPoints: Int
)