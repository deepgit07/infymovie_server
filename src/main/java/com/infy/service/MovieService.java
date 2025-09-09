package com.infy.service;

import com.infy.dto.Movie;
import com.infy.exception.MovieException;

import java.util.List;

public interface MovieService {

    public Integer addMovie(Movie movie) throws MovieException;

    public List<Movie> getAllMovies() throws MovieException;

    public Integer updateMovieRating(Integer movieId, Float rating) throws MovieException;

    public Integer deleteMovie(Integer movieId) throws MovieException;

}
