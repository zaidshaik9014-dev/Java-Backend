package com.zaid.moviebooking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zaid.moviebooking.dto.MovieRequestDto;
import com.zaid.moviebooking.dto.MovieResponseDto;
import com.zaid.moviebooking.service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Add Movie
    @PostMapping
    public ResponseEntity<MovieResponseDto> addMovie(
            @Valid @RequestBody MovieRequestDto dto) {

        return new ResponseEntity<>(
                movieService.addMovie(dto),
                HttpStatus.CREATED
        );
    }

    // Get All Movies
    @GetMapping
    public ResponseEntity<List<MovieResponseDto>> getAllMovies() {

        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // Get Movie By ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDto> getMovieById(
            @PathVariable Long id) {

        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    // Update Movie
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponseDto> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequestDto dto) {

        return ResponseEntity.ok(movieService.updateMovie(id, dto));
    }

    // Delete Movie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {

        movieService.deleteMovie(id);

        return ResponseEntity.noContent().build();
    }
}