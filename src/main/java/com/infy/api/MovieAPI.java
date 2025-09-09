package com.infy.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infy.dto.Movie;
import com.infy.exception.MovieException;
import com.infy.service.MovieService;

import jakarta.validation.Valid;

//@CrossOrigin(origins = "*")
@CrossOrigin(origins = { "http://localhost:4200", "http://localhost:3000" })
@RestController
@RequestMapping("/movies")
public class MovieAPI {
	// code
	@Autowired
	private Environment environment;
	// code
	@Autowired
	private MovieService movieService;

	@PostMapping(value = "/add")
	public ResponseEntity<String> addMovie(@Valid @RequestBody Movie movie) throws MovieException {
		Integer movieId = movieService.addMovie(movie);
		String response = environment.getProperty("MovieAPI.MOVIE_ADDED_SUCCESS") + movieId;
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Movie>> getAllMovies() throws MovieException {
		return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
	}

	@PutMapping
	public ResponseEntity<String> updateMovieRating(@Valid @RequestBody Movie movie) throws MovieException {
		movieService.updateMovieRating(movie.getMovieId(), movie.getRating());
		return new ResponseEntity<>(environment.getProperty("MovieAPI.MOVIE_UPDATED_SUCCESS"), HttpStatus.OK);
	}

	@DeleteMapping(value = "/{movieId}")
	public ResponseEntity<String> deleteMovie(@PathVariable(name = "movieId") Integer movieId) throws MovieException {
		movieService.deleteMovie(movieId);
		return new ResponseEntity<>(environment.getProperty("MovieAPI.MOVIE_DELETED_SUCCESS"), HttpStatus.OK);
	}

}
