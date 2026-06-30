package com.example.cinemareview.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinemareview.data.model.Movie
import com.example.cinemareview.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch


class MovieViewModel : ViewModel() {

    private val repository = MovieRepository()

    private val _allMovies = MutableStateFlow<List<Movie>>(emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedEmotion = MutableStateFlow<String?>(null)
    val selectedEmotion: StateFlow<String?> = _selectedEmotion.asStateFlow()

    private val _minRating = MutableStateFlow(0)
    val minRating: StateFlow<Int> = _minRating.asStateFlow()

    private val _filteredMovies = MutableStateFlow<List<Movie>>(emptyList())
    val filteredMovies: StateFlow<List<Movie>> = _filteredMovies.asStateFlow()

    init {
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            repository.getMovies().collect { movies ->
                _allMovies.value = movies
                applyFilters()
            }
        }
    }

    private fun applyFilters() {
        val query = _searchQuery.value
        val emotion = _selectedEmotion.value
        val rating = _minRating.value

        _filteredMovies.value = _allMovies.value.filter { movie ->
            val matchesQuery = movie.title.contains(query, ignoreCase = true)
            val matchesEmotion = emotion == null || movie.emotion == emotion
            val matchesRating = movie.rating >= rating
            matchesQuery && matchesEmotion && matchesRating
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun onEmotionFilterChange(emotion: String?) {
        _selectedEmotion.value = emotion
        applyFilters()
    }

    fun onRatingFilterChange(rating: Int) {
        _minRating.value = rating
        applyFilters()
    }

    fun addMovie(movie: Movie) {
        repository.addMovie(movie)
    }

    fun deleteMovie(movieId: String) {
        repository.deleteMovie(movieId)
    }
}