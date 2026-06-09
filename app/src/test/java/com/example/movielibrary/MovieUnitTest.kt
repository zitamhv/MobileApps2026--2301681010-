package com.example.movielibrary

import com.example.movielibrary.data.Movie
import org.junit.Assert
import org.junit.Test

class MovieUnitTest {

    @Test
    fun movieTitle_isCorrect() {
        val movie = Movie(1, "Inception", "Sci-Fi", 2010, 9.0, "Test")

        Assert.assertEquals("Inception", movie.title)
    }

    @Test
    fun movieGenre_isCorrect() {
        val movie = Movie(1, "Inception", "Sci-Fi", 2010, 9.0, "Test")

        Assert.assertEquals("Sci-Fi", movie.genre)
    }

    @Test
    fun movieYear_isCorrect() {
        val movie = Movie(1, "Inception", "Sci-Fi", 2010, 9.0, "Test")

        Assert.assertEquals(2010, movie.year)
    }

    @Test
    fun movieRating_isCorrect() {
        val movie = Movie(1, "Inception", "Sci-Fi", 2010, 9.0, "Test")

        Assert.assertEquals(9.0, movie.rating, 0.0)
    }
}