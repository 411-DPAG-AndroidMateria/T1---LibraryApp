package com.diana.t1_libraryapp.model

data class Book(
    val title: String,
    val author: String,
    val coverRes: Int,
    val rating: Float,
    val pages: Int,
    val audioLength: String,
    val language: String,
    val description: String
)