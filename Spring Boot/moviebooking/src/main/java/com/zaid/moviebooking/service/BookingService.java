package com.zaid.moviebooking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.zaid.moviebooking.dto.BookingRequestDto;
import com.zaid.moviebooking.dto.BookingResponseDto;
import com.zaid.moviebooking.entity.Booking;
import com.zaid.moviebooking.entity.Movie;
import com.zaid.moviebooking.exception.BookingAlreadyCancelledException;
import com.zaid.moviebooking.exception.ResourceNotFoundException;
import com.zaid.moviebooking.exception.SeatsUnavailableException;
import com.zaid.moviebooking.repository.BookingRepository;
import com.zaid.moviebooking.repository.MovieRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final MovieRepository movieRepository;

    public BookingService(
            BookingRepository bookingRepository,
            MovieRepository movieRepository) {

        this.bookingRepository = bookingRepository;
        this.movieRepository = movieRepository;
    }

    // Create Booking
    public BookingResponseDto createBooking(BookingRequestDto dto) {

        // Step 1: Find Movie
        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with ID: " + dto.getMovieId()
                        ));

        // Step 2: Check seat availability
        if (movie.getAvailableSeats() < dto.getNumberOfSeats()) {

            throw new SeatsUnavailableException(
                    "Not enough seats available"
            );
        }

        // Step 3: Create Booking
        Booking booking = new Booking();

        booking.setMovieId(dto.getMovieId());
        booking.setCustomerName(dto.getCustomerName());
        booking.setNumberOfSeats(dto.getNumberOfSeats());

        booking.setTotalAmount(
                movie.getTicketPrice() * dto.getNumberOfSeats()
        );

        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        // Step 4: Reduce available seats
        movie.setAvailableSeats(
                movie.getAvailableSeats() - dto.getNumberOfSeats()
        );

        movieRepository.save(movie);

        // Step 5: Save Booking
        Booking savedBooking = bookingRepository.save(booking);

        return convertToDto(savedBooking);
    }

    // Get All Bookings
    public List<BookingResponseDto> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // Get Booking By ID
    public BookingResponseDto getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with ID: " + id
                        ));

        return convertToDto(booking);
    }

    // Cancel Booking
    public BookingResponseDto cancelBooking(Long id) {

        // Step 1: Find Booking
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with ID: " + id
                        ));

        // Step 2: Check whether already cancelled
        if (booking.getStatus().equals("CANCELLED")) {

            throw new BookingAlreadyCancelledException(
                    "Booking is already cancelled"
            );
        }

        // Step 3: Find Movie
        Movie movie = movieRepository.findById(booking.getMovieId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with ID: " + booking.getMovieId()
                        ));

        // Step 4: Return seats
        movie.setAvailableSeats(
                movie.getAvailableSeats() + booking.getNumberOfSeats()
        );

        movieRepository.save(movie);

        // Step 5: Update Booking Status
        booking.setStatus("CANCELLED");

        Booking updatedBooking = bookingRepository.save(booking);

        return convertToDto(updatedBooking);
    }

    // Convert Entity to Response DTO
    private BookingResponseDto convertToDto(Booking booking) {

        BookingResponseDto dto = new BookingResponseDto();

        dto.setId(booking.getId());
        dto.setMovieId(booking.getMovieId());
        dto.setCustomerName(booking.getCustomerName());
        dto.setNumberOfSeats(booking.getNumberOfSeats());
        dto.setTotalAmount(booking.getTotalAmount());
        dto.setBookingTime(booking.getBookingTime());
        dto.setStatus(booking.getStatus());

        return dto;
    }
}
