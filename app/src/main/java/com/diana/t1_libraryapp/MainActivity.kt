package com.diana.t1_libraryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.diana.t1_libraryapp.model.Book
import com.diana.t1_libraryapp.screens.BookDetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val sampleBook = Book(
                    title = "1984",
                    author = "George Orwell",
                    coverRes = R.drawable.don_quijote,
                    rating = 4.7f,
                    pages = 326,
                    audioLength = "11h 22m",
                    language = "ING",
                    description = "Distopía sobre vigilancia y control totalitario."
                )
                BookDetailScreen(book = sampleBook)
            }
        }
    }
}