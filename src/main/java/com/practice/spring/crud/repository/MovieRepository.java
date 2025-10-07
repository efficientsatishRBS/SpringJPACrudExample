package com.practice.spring.crud.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.practice.spring.crud.enums.MovieType;
import com.practice.spring.crud.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

	Optional<Movie> findByTitle(String title);

	List<Movie> findByType(MovieType type);

	Optional<Movie> findByTitleAndType(String title, MovieType type);

	@Query("Select m from Movie m where m.title=:title and m.type=:type")
	Optional<Movie> findByTitleAndTypeCustom(@Param("title") String title, @Param("type") MovieType type);
	

}
