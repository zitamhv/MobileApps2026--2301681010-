package com.example.movielibrary.data

data class Movie(
    val id: Int = 0,
    val title: String,
    val genre: String,
    val year: Int,
    val rating: Double,
    val notes: String
)