package com.hotelplatform.availabilityservice.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "availabilities")
public class Availability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long hotelId;
    private String roomType;
    private LocalDate availableDate;
    private Integer totalRooms;
    private Integer availableRooms;
    private Boolean active;

    public Availability() {
    }

    public Availability(Long id, Long hotelId, String roomType, LocalDate availableDate,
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

    public void setId(Long id) { this.id = id; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setAvailableDate(LocalDate availableDate) { this.availableDate = availableDate; }
    public void setTotalRooms(Integer totalRooms) { this.totalRooms = totalRooms; }
    public void setAvailableRooms(Integer availableRooms) { this.availableRooms = availableRooms; }
    public void setActive(Boolean active) { this.active = active; }
}