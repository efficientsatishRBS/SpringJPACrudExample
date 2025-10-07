package com.practice.spring.crud.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.spring.crud.enums.MovieType;
import com.practice.spring.crud.model.Movie;
import com.practice.spring.crud.service.MovieCrudService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movies")
@Validated
public class MovieController {

	private final MovieCrudService crudService;

	public MovieController(MovieCrudService crudService) {
		this.crudService = crudService;
	}

	@PostMapping
	public ResponseEntity<Movie> createMovie(@RequestBody @Valid Movie movie) {
		Movie savedMovie = crudService.createMovie(movie);
		
		return new ResponseEntity<Movie>(savedMovie, HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<Movie> getMovie(@PathVariable("id") Long movieId) {
		return ResponseEntity.ok(crudService.getMovieById(movieId));
	}
	
	@GetMapping("/search/all")
	public ResponseEntity<List<Movie>> getAllMovies() {
		return ResponseEntity.ok(crudService.getAllMovies());
	}
	
	@GetMapping("/search/by-title")
	public ResponseEntity<Movie> getMovieByTitle(@RequestParam String title) {
		return ResponseEntity.ok(crudService.findMovieByTitle(title));
	}
	
	@GetMapping("/search/by-titleAndType")
	public ResponseEntity<Movie> getMovieByTitleAndType(@RequestParam String title, @RequestParam MovieType type) {
		return ResponseEntity.ok(crudService.findMovieByTitleAndType(title, type));
		
	}
	
	@GetMapping("/search/by-type")
	public ResponseEntity<List<Movie>> getMoviesByType(@RequestParam MovieType type) {
		return ResponseEntity.ok(crudService.findMovieByType(type));
		
	}
	
	@GetMapping("/search/by-titleAndType-custom")
	public ResponseEntity<Movie> getMovieByTitleAndTypeCustom(@RequestParam String title, @RequestParam MovieType type) {
		return ResponseEntity.ok(crudService.findMovieByTitleAndTypeCustom(title, type));
		
	}

	@PutMapping("/{id}")
	public ResponseEntity<Movie> updateMovie(@PathVariable("id") Long movieId, @RequestBody Movie movie) {
		if (movieId !=movie.getMovieId()) {
			throw new IllegalArgumentException("mismatch in movie Id");
		}
		return ResponseEntity.ok(crudService.updateMovie(movie));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Movie> patchMovie(@PathVariable("id") Long movieId, @RequestBody Map<String, Object> updates) {
		return ResponseEntity.ok(crudService.patchMovie(movieId, updates));
	}
	
	

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMovie(@PathVariable("id") Long movieId) {
		crudService.deleteMovieById(movieId);
		return ResponseEntity.noContent().build();
	}
	
	@PatchMapping("/{id}/rating")
	public ResponseEntity<Movie> updateMovieRatingById(@PathVariable("id") Long movieId, @RequestBody Map<String, Object> updates) {
		return ResponseEntity.ok(crudService.updateMovieRatingById(movieId, Double.parseDouble(updates.get("rating").toString())));
	}
	
	

}
