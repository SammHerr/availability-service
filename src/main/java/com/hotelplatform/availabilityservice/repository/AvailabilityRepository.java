package com.hotelplatform.availabilityservice.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelplatform.availabilityservice.entity.Availability;


public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    Optional<Availability> findByHotelIdAndRoomTypeAndAvailableDateAndActiveTrue(
            Long hotelId,
            String roomType,
            LocalDate availableDate
    );
}