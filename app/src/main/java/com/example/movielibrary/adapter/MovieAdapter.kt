package com.example.movielibrary.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movielibrary.data.Movie
import com.example.movielibrary.databinding.ItemMovieBinding

class MovieAdapter(
    private var movies: List<Movie>,
    private val onEdit: (Movie) -> Unit,
    private val onDelete: (Movie) -> Unit,
    private val onShare: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(
        private val binding: ItemMovieBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.titleText.text = movie.title
            binding.metaText.text = "${movie.genre} • ${movie.year} • ${movie.rating}/10"
            binding.notesText.text = movie.notes

            binding.editButton.setOnClickListener {
                onEdit(movie)
            }

            binding.deleteButton.setOnClickListener {
                onDelete(movie)
            }

            binding.shareButton.setOnClickListener {
                onShare(movie)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies[position])
    }

    override fun getItemCount(): Int = movies.size

    fun updateData(newMovies: List<Movie>) {
        movies = newMovies
        notifyDataSetChanged()
    }
}