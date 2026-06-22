package com.hotelplatform.availabilityservice.dto;

public record AvailabilityCheckResponse(
        boolean available,
        Integer availableRooms,
        String message
) {
}