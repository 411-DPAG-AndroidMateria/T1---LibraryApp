package com.diana.t1_libraryapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.diana.t1_libraryapp.model.Book

val DarkBackground = Color(0xFF1C1C2E)
val OliveGreen = Color(0xFF7A8C5E)
val OliveDark = Color(0xFF4A5C3E)
val GoldButton = Color(0xFFD4A843)
val LightBeige = Color(0xFFF5F0E8)

@Composable
fun BookDetailScreen(book: Book) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBeige)
            .verticalScroll(rememberScrollState())
    ) {
        BookHeaderSection(book = book)
        Spacer(modifier = Modifier.height(20.dp))
        ActionButtonsSection()
        Spacer(modifier = Modifier.height(20.dp))
        DescriptionSection(description = book.description)
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun BookHeaderSection(book: Book) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(480.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(OliveGreen, OliveDark, DarkBackground)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // ── Imagen ──
            Image(
                painter = painterResource(id = book.coverRes),
                contentDescription = "Portada de ${book.title}",
                modifier = Modifier
                    .width(180.dp)
                    .height(250.dp)
                    .shadow(
                        elevation = 24.dp,
                        shape = RoundedCornerShape(12.dp),
                        ambientColor = Color.Black.copy(alpha = 0.8f),
                        spotColor = Color.Black.copy(alpha = 0.8f)
                    )
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ── Título ──
            Text(
                text = book.title,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // ── Autor ──
            Text(
                text = book.author,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.65f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ── Pills dentro del header ──
            BookStatsSection(book = book)

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun BookStatsSection(book: Book) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatItem(label = "RATING", value = book.rating.toString())
        StatItem(label = "PAG", value = book.pages.toString())
        StatItem(label = "AUDIO", value = book.audioLength)
        StatItem(label = "LENG", value = book.language)
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 4.dp,
        modifier = Modifier.wrapContentWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                fontSize = 9.sp,
                color = Color.Gray,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBackground
            )
        }
    }
}

@Composable
fun ActionButtonsSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = { },
            modifier = Modifier
                .weight(1f)
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GoldButton),
            shape = RoundedCornerShape(28.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "Leer ahora",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
        Button(
            onClick = { },
            modifier = Modifier.size(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GoldButton),
            shape = RoundedCornerShape(28.dp),
            contentPadding = PaddingValues(0.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "♪",
                fontSize = 26.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DescriptionSection(description: String) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text = "Descripción",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = description,
            fontSize = 14.sp,
            color = Color.Gray,
            lineHeight = 22.sp
        )
    }
}