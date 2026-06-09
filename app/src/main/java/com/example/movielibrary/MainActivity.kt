package com.example.movielibrary

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movielibrary.adapter.MovieAdapter
import com.example.movielibrary.data.Movie
import com.example.movielibrary.databinding.ActivityMainBinding
import com.example.movielibrary.viewmodel.MovieViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val movieViewModel: MovieViewModel by viewModels()
    private lateinit var movieAdapter: MovieAdapter
    private var allMovies: List<Movie> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupButtons()
        observeMovies()
    }

    override fun onResume() {
        super.onResume()
        movieViewModel.loadMovies()
    }

    private fun setupRecyclerView() {
        movieAdapter = MovieAdapter(
            movies = emptyList(),
            onEdit = { movie ->
                val intent = Intent(this, AddEditMovieActivity::class.java)
                intent.putExtra("movie_id", movie.id)
                startActivity(intent)
            },
            onDelete = { movie ->
                movieViewModel.deleteMovie(movie.id)
            },
            onShare = { movie ->
                shareMovie(movie)
            }
        )

        binding.moviesRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.moviesRecyclerView.adapter = movieAdapter
    }

    private fun setupButtons() {
        binding.addMovieButton.setOnClickListener  {
            startActivity(Intent(this, AddEditMovieActivity::class.java))
        }

        binding.searchEditText.setOnEditorActionListener { _, _, _ ->
            filterMovies()
            false
        }

        binding.searchEditText.setOnKeyListener { _, _, _ ->
            binding.searchEditText.post {
                filterMovies()
            }
            false
        }
    }

    private fun observeMovies() {
        movieViewModel.movies.observe(this) { movies ->
            allMovies = movies
            movieAdapter.updateData(movies)
            updateEmptyState(movies)
        }
    }

    private fun filterMovies() {
        val query = binding.searchEditText.text.toString().trim().lowercase()

        val filteredMovies = if (query.isEmpty()) {
            allMovies
        } else {
            allMovies.filter {
                it.title.lowercase().contains(query) ||
                        it.genre.lowercase().contains(query)
            }
        }

        movieAdapter.updateData(filteredMovies)
        updateEmptyState(filteredMovies)
    }

    private fun updateEmptyState(movies: List<Movie>) {
        binding.emptyText.visibility = if (movies.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun shareMovie(movie: Movie) {
        val text = """
            Филм: ${movie.title}
            Жанр: ${movie.genre}
            Година: ${movie.year}
            Рейтинг: ${movie.rating}/10
            Бележки: ${movie.notes}
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_TEXT, text)

        startActivity(Intent.createChooser(intent, "Сподели филм"))
    }
}