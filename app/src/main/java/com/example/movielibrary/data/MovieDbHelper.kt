package com.example.movielibrary.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MovieDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE movies (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                genre TEXT NOT NULL,
                year INTEGER NOT NULL,
                rating REAL NOT NULL,
                notes TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS movies")
        onCreate(db)
    }

    fun addMovie(movie: Movie): Long {
        val values = ContentValues().apply {
            put("title", movie.title)
            put("genre", movie.genre)
            put("year", movie.year)
            put("rating", movie.rating)
            put("notes", movie.notes)
        }
        return writableDatabase.insert("movies", null, values)
    }

    fun getAllMovies(): List<Movie> {
        val movies = mutableListOf<Movie>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM movies ORDER BY id DESC", null)

        while (cursor.moveToNext()) {
            movies.add(
                Movie(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("genre")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("year")),
                    cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),
                    cursor.getString(cursor.getColumnIndexOrThrow("notes"))
                )
            )
        }

        cursor.close()
        return movies
    }

    fun getMovieById(id: Int): Movie? {
        val cursor = readableDatabase.rawQuery(
            "SELECT * FROM movies WHERE id = ?",
            arrayOf(id.toString())
        )

        val movie = if (cursor.moveToFirst()) {
            Movie(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("title")),
                cursor.getString(cursor.getColumnIndexOrThrow("genre")),
                cursor.getInt(cursor.getColumnIndexOrThrow("year")),
                cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),
                cursor.getString(cursor.getColumnIndexOrThrow("notes"))
            )
        } else {
            null
        }

        cursor.close()
        return movie
    }

    fun updateMovie(movie: Movie): Int {
        val values = ContentValues().apply {
            put("title", movie.title)
            put("genre", movie.genre)
            put("year", movie.year)
            put("rating", movie.rating)
            put("notes", movie.notes)
        }

        return writableDatabase.update(
            "movies",
            values,
            "id = ?",
            arrayOf(movie.id.toString())
        )
    }

    fun deleteMovie(id: Int): Int {
        return writableDatabase.delete("movies", "id = ?", arrayOf(id.toString()))
    }

    companion object {
        private const val DATABASE_NAME = "movie_library.db"
        private const val DATABASE_VERSION = 1
    }
}

