package com.zaid.moviebooking.dto;

import java.time.LocalDate;

public class MovieResponseDto {

    private Long id;
    private String title;
    private String genre;
    private String language;
    private Integer durationMinutes;
    private LocalDate releaseDate;
    private String description;
    private Integer totalSeats;
    private Integer availableSeats;
    private Double ticketPrice;

    public MovieResponseDto() {
    }

    public MovieResponseDto(
        Long id,
        String title,
        String genre,
        String language,
        Integer durationMinutes,
        LocalDate releaseDate,
        String description,
        Integer totalSeats,
        Integer availableSeats,
        Double ticketPrice) {

    this.id = id;
    this.title = title;
    this.genre = genre;
    this.language = language;
    this.durationMinutes = durationMinutes;
    this.releaseDate = releaseDate;
    this.description = description;
    this.totalSeats = totalSeats;
    this.availableSeats = availableSeats;
    this.ticketPrice = ticketPrice;
}

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}