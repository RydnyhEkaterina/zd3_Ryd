package com.example.zd3

data class Movie(
    val title: String,
    val poster: String,
    val description: String,
    val year: String = "",
    val imdbID: String = ""
)