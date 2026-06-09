package com.example.movielibrary

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.movielibrary.data.Movie
import com.example.movielibrary.databinding.ActivityAddEditMovieBinding
import com.example.movielibrary.viewmodel.MovieViewModel

class AddEditMovieActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditMovieBinding
    private val movieViewModel: MovieViewModel by viewModels()

    private var movieId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddEditMovieBinding.inflate(layoutInflater)
        setContentView(binding.root)

        movieId = intent.getIntExtra("movie_id", -1)

        if (movieId != -1) {
            binding.screenTitle.text = "Редактирай филм"
            loadMovieData()
        } else {
            binding.screenTitle.text = "Добави филм"
        }

        binding.saveButton.setOnClickListener {
            saveMovie()
        }
    }

    private fun loadMovieData() {
        val movie = movieViewModel.getMovieById(movieId)

        if (movie != null) {
            binding.titleInput.setText(movie.title)
            binding.genreInput.setText(movie.genre)
            binding.yearInput.setText(movie.year.toString())
            binding.ratingInput.setText(movie.rating.toString())
            binding.notesInput.setText(movie.notes)
        }
    }

    private fun saveMovie() {
        val title = binding.titleInput.text.toString().trim()
        val genre = binding.genreInput.text.toString().trim()
        val yearText = binding.yearInput.text.toString().trim()
        val ratingText = binding.ratingInput.text.toString().trim()
        val notes = binding.notesInput.text.toString().trim()

        if (title.isEmpty() || genre.isEmpty() || yearText.isEmpty() || ratingText.isEmpty()) {
            Toast.makeText(this, "Попълни всички задължителни полета", Toast.LENGTH_SHORT).show()
            return
        }

        val year = yearText.toIntOrNull()
        val rating = ratingText.toDoubleOrNull()

        if (year == null || rating == null) {
            Toast.makeText(this, "Годината и рейтингът трябва да са числа", Toast.LENGTH_SHORT).show()
            return
        }

        if (rating < 0 || rating > 10) {
            Toast.makeText(this, "Рейтингът трябва да е между 0 и 10", Toast.LENGTH_SHORT).show()
            return
        }

        val movie = Movie(
            id = if (movieId == -1) 0 else movieId,
            title = title,
            genre = genre,
            year = year,
            rating = rating,
            notes = notes
        )

        if (movieId == -1) {
            movieViewModel.addMovie(movie)
            Toast.makeText(this, "Филмът е добавен", Toast.LENGTH_SHORT).show()
        } else {
            movieViewModel.updateMovie(movie)
            Toast.makeText(this, "Филмът е редактиран", Toast.LENGTH_SHORT).show()
        }

        finish()
    }
}