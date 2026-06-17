package com.hotelplatform.availabilityservice.dto;

import java.time.LocalDate;

public class AvailabilityResponseDTO {

    private Long id;
    private Long hotelId;
    private String roomType;
    private LocalDate availableDate;
    private Integer totalRooms;
    private Integer availableRooms;
    private Boolean active;

    public AvailabilityResponseDTO() {
    }

    public AvailabilityResponseDTO(Long id, Long hotelId, String roomType, LocalDate availableDate,
                                    Integer totalRooms, Integer availableRooms, Boolean active) {
        this.id = id;
        this.hotelId = hotelId;
        this.roomType = roomType;
        this.availableDate = availableDate;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.active = active;
    }

    public Long getId() { return id; }
    public Long getHotelId() { return hotelId; }
    public String getRoomType() { return roomType; }
    public LocalDate getAvailableDate() { return availableDate; }
    public Integer getTotalRooms() { return totalRooms; }
    public Integer getAvailableRooms() { return availableRooms; }
    public Boolean getActive() { return active; }
}