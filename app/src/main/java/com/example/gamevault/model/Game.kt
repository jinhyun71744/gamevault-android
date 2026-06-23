package com.example.gamevault.model

data class Game(
    val imageResId: Int,
    val title: String,
    val developer: String,
    val genre: String,
    val price: String,
    val releaseDate: String,
    val description: String
)
