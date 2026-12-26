package com.zaid.moviebooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.zaid.moviebooking.dto.MovieRequestDto;
import com.zaid.moviebooking.dto.MovieResponseDto;
import com.zaid.moviebooking.entity.Movie;
import com.zaid.moviebooking.exception.ResourceNotFoundException;
import com.zaid.moviebooking.exception.SeatsUnavailableException;
import com.zaid.moviebooking.repository.MovieRepository;

@Service
public class MovieService {

        private final MovieRepository movieRepository;

        public MovieService(MovieRepository movieRepository) {
                this.movieRepository = movieRepository;
        }

        // Add Movie
        public MovieResponseDto addMovie(MovieRequestDto dto) {

                Movie movie = new Movie();

                movie.setTitle(dto.getTitle());
                movie.setGenre(dto.getGenre());
                movie.setLanguage(dto.getLanguage());
                movie.setDurationMinutes(dto.getDurationMinutes());
                movie.setReleaseDate(dto.getReleaseDate());
                movie.setDescription(dto.getDescription());

                movie.setTotalSeats(dto.getTotalSeats());
                movie.setAvailableSeats(dto.getTotalSeats());
                movie.setTicketPrice(dto.getTicketPrice());

                Movie savedMovie = movieRepository.save(movie);

                return convertToDto(savedMovie);
        }

        // Get All Movies
        public List<MovieResponseDto> getAllMovies() {

                return movieRepository.findAll()
                                .stream()
                                .map(this::convertToDto)
                                .toList();
        }

        // Get Movie By ID
        public MovieResponseDto getMovieById(Long id) {

                Movie movie = movieRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Movie not found with ID: " + id));

                return convertToDto(movie);
        }

        // Update Movie
        public MovieResponseDto updateMovie(Long id, MovieRequestDto dto) {

                Movie movie = movieRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Movie not found with ID: " + id));

                movie.setTitle(dto.getTitle());
                movie.setGenre(dto.getGenre());
                movie.setLanguage(dto.getLanguage());
                movie.setDurationMinutes(dto.getDurationMinutes());
                movie.setReleaseDate(dto.getReleaseDate());
                movie.setDescription(dto.getDescription());
                int bookedSeats = movie.getTotalSeats() - movie.getAvailableSeats();

                if (dto.getTotalSeats() < bookedSeats) {
                        throw new SeatsUnavailableException(
                                        "Total seats cannot be less than booked seats: " + bookedSeats);
                }

                movie.setTotalSeats(dto.getTotalSeats());
                movie.setAvailableSeats(dto.getTotalSeats() - bookedSeats);
                movie.setTicketPrice(dto.getTicketPrice());

                Movie updatedMovie = movieRepository.save(movie);

                return convertToDto(updatedMovie);
        }

        // Delete Movie
        public void deleteMovie(Long id) {

                Movie movie = movieRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Movie not found with ID: " + id));

                movieRepository.delete(movie);
        }

        // Convert Entity to Response DTO
        private MovieResponseDto convertToDto(Movie movie) {

                return new MovieResponseDto(
                                movie.getId(),
                                movie.getTitle(),
                                movie.getGenre(),
                                movie.getLanguage(),
                                movie.getDurationMinutes(),
                                movie.getReleaseDate(),
                                movie.getDescription(),
                                movie.getTotalSeats(),
                                movie.getAvailableSeats(),
                                movie.getTicketPrice());
        }
}