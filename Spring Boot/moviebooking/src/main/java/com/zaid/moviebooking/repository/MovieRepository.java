package com.zaid.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.zaid.moviebooking.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

}