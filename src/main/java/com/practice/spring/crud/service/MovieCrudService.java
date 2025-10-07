package com.practice.spring.crud.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.practice.spring.crud.enums.MovieType;
import com.practice.spring.crud.exceptions.ResourceNotFoundException;
import com.practice.spring.crud.model.Movie;
import com.practice.spring.crud.repository.MovieRepository;

import jakarta.transaction.Transactional;

@Service
public class MovieCrudService {

	public final MovieRepository movieRepository;

	public MovieCrudService(MovieRepository orderRepository) {
		this.movieRepository = orderRepository;
	}

	public Movie createMovie(Movie movie) {
		return movieRepository.save(movie);
	}

	public Movie getMovieById(Long movieId) {
		return movieRepository.findById(movieId)
				.orElseThrow(() -> new ResourceNotFoundException("Movie with ID" + movieId + " is not present"));
	}
	
	public List<Movie> getAllMovies() {
		return movieRepository.findAll();
	}

	public Movie updateMovie(Movie movie) {
		return movieRepository.save(movie);
	}

	public void deleteMovieById(Long movieId) {
		movieRepository.deleteById(movieId);
	}

	public Movie findMovieByTitle(String title) {
		return movieRepository.findByTitle(title)
				.orElseThrow(() -> new ResourceNotFoundException("Movie with title " + title + " is not present"));
	}

	public Movie findMovieByTitleAndType(String title, MovieType type) {
		return movieRepository.findByTitleAndType(title, type).orElseThrow(
				() -> new ResourceNotFoundException("Moview with title" + title + " and type" + type + " not found"));
	}
	
	public Movie findMovieByTitleAndTypeCustom(String title, MovieType type) {
		return movieRepository.findByTitleAndTypeCustom(title, type).orElseThrow(
				() -> new ResourceNotFoundException("Moview with title" + title + " and type" + type + " not found"));
	}
	
	
	public List<Movie> findMovieByType(MovieType type) {
		return movieRepository.findByType(type);
	}

	public Movie patchMovie(Long movieId, Map<String, Object> updatedFields) {

		Movie existingMovie = movieRepository.findById(movieId)
				.orElseThrow(() -> new ResourceNotFoundException("Movie with ID" + movieId + " is not present"));

		updatedFields.forEach((key, value) -> {
			switch (key) {
			case "title": {
				existingMovie.setTitle((String) value);
				break;
			}
			case "type": {
				if (value instanceof String) {
					existingMovie.setType(MovieType.valueOf((String) value));
				}
				break;
			}
			case "releaseDate": {
				if (value instanceof String) {
					// Parse String to LocalDateTime
					DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
					existingMovie.setReleaseDate(LocalDateTime.parse((String) value, formatter));
				}
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + key);
			}
		});

		return movieRepository.save(existingMovie);

	}
	
	@Transactional
	public Movie updateMovieRatingById(Long movieId, Double rating) {
		Movie existingMovie = movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException("Movie with ID" + movieId + " is not present"));
		existingMovie.setRating(rating);
		return existingMovie;
	}

}
