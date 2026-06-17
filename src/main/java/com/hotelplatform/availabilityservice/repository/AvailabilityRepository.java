package com.hotelplatform.availabilityservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelplatform.availabilityservice.entity.Availability;

public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
}