package com.example.movielibrary.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.movielibrary.data.Movie
import com.example.movielibrary.repository.MovieRepository

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MovieRepository(application)

    val movies = MutableLiveData<List<Movie>>()

    fun loadMovies() {
        movies.value = repository.getAllMovies()
    }

    fun addMovie(movie: Movie) {
        repository.addMovie(movie)
        loadMovies()
    }

    fun updateMovie(movie: Movie) {
        repository.updateMovie(movie)
        loadMovies()
    }

    fun deleteMovie(id: Int) {
        repository.deleteMovie(id)
        loadMovies()
    }

    fun getMovieById(id: Int): Movie? {
        return repository.getMovieById(id)
    }
}