@file:OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)

package com.example.cinemareview.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cinemareview.data.model.Movie
import com.example.cinemareview.viewmodel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMovieScreen(
    viewModel: MovieViewModel,
    onMovieAdded: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(0) }
    var selectedEmotion by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }
    var posterUri by remember { mutableStateOf<Uri?>(null) }
    var titleError by remember { mutableStateOf(false) }

    val genres = listOf("Drama", "Action", "Criminal", "Comedy", "Thriller", "Horror", "Sci-Fi", "Anime", "Other")

    // Launcher for photo choosing
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        posterUri = uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "New Movie",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E)
                )
            )
        },
        containerColor = Color(0xFF1A1A2E)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Poster or Picture
            SectionLabel("🖼️ Movie Poster")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = 2.dp,
                        color = if (posterUri != null)
                            Color(0xFFE040FB)
                        else
                            Color(0xFF3D3D5C),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { photoPicker.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (posterUri != null) {
                    AsyncImage(
                        model = posterUri,
                        contentDescription = "Movie poster",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = null,
                            tint = Color(0xFF3D3D5C),
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            "Tap to add poster",
                            color = Color(0xFF3D3D5C),
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // Title
            SectionLabel("🎬 Movie Title")
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    titleError = false
                },
                placeholder = { Text("e.g. Inception", color = Color.Gray) },
                isError = titleError,
                supportingText = {
                    if (titleError) Text(
                        "Please enter a title",
                        color = Color(0xFFE57373)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFE040FB),
                    unfocusedBorderColor = Color(0xFF3D3D5C),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color(0xFFE040FB)
                )
            )

            // Жанр
            SectionLabel("🎭 Genre")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                genres.chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { g ->
                            FilterChip(
                                selected = genre == g,
                                onClick = { genre = if (genre == g) "" else g },
                                label = { Text(g, fontSize = 13.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFE040FB),
                                    selectedLabelColor = Color.White,
                                    containerColor = Color(0xFF2A2A3E),
                                    labelColor = Color(0xFFBBBBCC)
                                )
                            )
                        }
                    }
                }
            }

            // Rate
            SectionLabel("⭐ Rating")
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    IconButton(onClick = { rating = index + 1 }) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = if (index < rating)
                                Color(0xFFFFD700)
                            else
                                Color(0xFF3D3D5C),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (rating > 0) "$rating / 5" else "Not rated",
                    color = if (rating > 0) Color(0xFFFFD700) else Color.Gray,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Emotion
            SectionLabel("😊 Mood")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                emotions.forEach { emotion ->
                    FilterChip(
                        selected = selectedEmotion == emotion,
                        onClick = {
                            selectedEmotion =
                                if (selectedEmotion == emotion) "" else emotion
                        },
                        label = { Text(emotion, fontSize = 20.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF3D1A5C),
                            containerColor = Color(0xFF2A2A3E)
                        )
                    )
                }
            }

            // Comment
            SectionLabel("💬 My Thoughts")
            OutlinedTextField(
                value = comment,
                onValueChange = { comment = it },
                placeholder = {
                    Text(
                        "How did this movie make you feel?",
                        color = Color.Gray
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp),
                shape = RoundedCornerShape(14.dp),
                maxLines = 5,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFE040FB),
                    unfocusedBorderColor = Color(0xFF3D3D5C),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color(0xFFE040FB)
                )
            )

            // Save button
            Button(
                onClick = {
                    if (title.isBlank()) {
                        titleError = true
                        return@Button
                    }
                    viewModel.addMovie(
                        Movie(
                            title = title.trim(),
                            genre = genre,
                            rating = rating,
                            emotion = selectedEmotion,
                            comment = comment.trim(),
                            posterUri = posterUri?.toString() ?: ""
                        )
                    )
                    onMovieAdded()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE040FB)
                )
            ) {
                Text(
                    "Save Movie",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        color = Color(0xFFBBBBCC),
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold
    )
}