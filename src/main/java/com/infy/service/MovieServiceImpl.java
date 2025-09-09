package com.infy.service;

import com.infy.dto.Movie;
import com.infy.entity.MovieEntity;
import com.infy.exception.MovieException;
import com.infy.repository.MovieRepository;
import com.infy.validator.MovieValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieDAO;

    @Override
    public Integer addMovie(Movie movie) throws MovieException {
        MovieValidator.validateRating(movie.getRating());
        Optional<MovieEntity> optional = movieDAO.findByName(movie.getName());
        if (optional.isPresent()) {
            throw new MovieException("MovieService.MOVIE_NAME_ALREADY_PRESENT");
        }
        MovieEntity entity = new MovieEntity();
        entity.setName(movie.getName());
        entity.setRating(movie.getRating());
        entity = movieDAO.save(entity);
        return entity.getMovieId();
    }

    @Override
    public List<Movie> getAllMovies() throws MovieException {
        List<Movie> movies = new ArrayList<>();
        Optional<Iterable<MovieEntity>> optional = Optional.of(movieDAO.findAll());
        Iterable<MovieEntity> iterable = optional.get();
        for (MovieEntity movie : iterable) {
            Movie movie2 = new Movie();
            movie2.setMovieId(movie.getMovieId());
            movie2.setName(movie.getName());
            movie2.setRating(movie.getRating());
            movies.add(movie2);
        }
        return movies;
    }

    @Override
    public Integer updateMovieRating(Integer movieId, Float rating) throws MovieException {
        MovieValidator.validateRating(rating);
        Optional<MovieEntity> optional = movieDAO.findById(movieId);
        if (!optional.isEmpty()) {
            MovieEntity movie = optional.get();
            movie.setRating(rating);
        } else {
            throw new MovieException("MovieService.MOVIE_NOT_FOUND");
        }
        return movieId;
    }

    @Override
    public Integer deleteMovie(Integer movieId) throws MovieException {
        Optional<MovieEntity> optional = movieDAO.findById(movieId);
        if (optional.isPresent()) {
            movieDAO.delete(optional.get());
        } else {
            throw new MovieException("MovieService.MOVIE_NOT_FOUND");
        }
        return movieId;
    }

}
