package com.practice.spring.crud.model;

import java.time.LocalDateTime;

import com.practice.spring.crud.enums.MovieType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "movies")
public class Movie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="movie_id")
	private Long movieId;
	
	@Column(name="movie_title")
	@NotBlank(message = "Movie title is mandatory")
	private String title;
	
	@Column(name="movie_release_time")
	private LocalDateTime releaseDate;
	
	@Column(name="movie_type")
	@NotNull(message="Movie type can not be null")
	@Enumerated(EnumType.STRING)
	private MovieType type;
	
	@Version
	private Integer version = 0;
	
	private Double rating = 0.0;
		
	
	public Movie() {
		
	}
	
	public Movie(String title, LocalDateTime releaseDate, MovieType type) {
		this.title = title;
		this.releaseDate = releaseDate;
		this.type = type;
		
	}

	public Long getMovieId() {
		return movieId;
	}

	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}

	public MovieType getType() {
		return type;
	}

	public void setType(MovieType type) {
		this.type = type;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}
	
	
	
	
	
	
	
	

}
