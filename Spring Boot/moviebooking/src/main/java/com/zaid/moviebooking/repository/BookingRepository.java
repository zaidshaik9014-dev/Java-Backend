package com.zaid.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.zaid.moviebooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}