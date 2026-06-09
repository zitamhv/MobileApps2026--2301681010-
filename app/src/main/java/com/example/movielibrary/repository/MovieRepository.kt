package com.example.movielibrary.repository

import android.content.Context
import com.example.movielibrary.data.Movie
import com.example.movielibrary.data.MovieDbHelper

class MovieRepository(context: Context) {

    private val dbHelper = MovieDbHelper(context)

    fun addMovie(movie: Movie): Long = dbHelper.addMovie(movie)

    fun getAllMovies(): List<Movie> = dbHelper.getAllMovies()

    fun getMovieById(id: Int): Movie? = dbHelper.getMovieById(id)

    fun updateMovie(movie: Movie): Int = dbHelper.updateMovie(movie)

    fun deleteMovie(id: Int): Int = dbHelper.deleteMovie(id)
}