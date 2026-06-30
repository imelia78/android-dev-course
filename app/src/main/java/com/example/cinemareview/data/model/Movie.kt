package com.example.cinemareview.data.model

import java.time.LocalDateTime


// default values provided for firebase
data class Movie(
    val id: String = "",
    val title: String = "",
    val genre: String = "",
    val rating: Int = 0,
    val emotion: String = "",
    val comment: String = "",
    val posterUri: String = "",
    val dateAdded: Long = System.currentTimeMillis()
)
