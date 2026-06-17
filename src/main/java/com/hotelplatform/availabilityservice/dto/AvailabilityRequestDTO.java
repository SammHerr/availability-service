package com.hotelplatform.availabilityservice.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AvailabilityRequestDTO {

    @NotNull(message = "El ID del hotel es obligatorio")
    private Long hotelId;

    @NotBlank(message = "El tipo de habitación es obligatorio")
    @Size(min = 3, max = 80, message = "El tipo de habitación debe tener entre 3 y 80 caracteres")
    private String roomType;

    @NotNull(message = "La fecha disponible es obligatoria")
    @FutureOrPresent(message = "La fecha debe ser actual o futura")
    private LocalDate availableDate;

    @NotNull(message = "El total de habitaciones es obligatorio")
    @Min(value = 1, message = "El total de habitaciones debe ser mínimo 1")
    private Integer totalRooms;

    @NotNull(message = "Las habitaciones disponibles son obligatorias")
    @Min(value = 0, message = "Las habitaciones disponibles no pueden ser negativas")
    private Integer availableRooms;

    public AvailabilityRequestDTO() {
    }

    public Long getHotelId() { return hotelId; }
    public String getRoomType() { return roomType; }
    public LocalDate getAvailableDate() { return availableDate; }
    public Integer getTotalRooms() { return totalRooms; }
    public Integer getAvailableRooms() { return availableRooms; }

    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setAvailableDate(LocalDate availableDate) { this.availableDate = availableDate; }
    public void setTotalRooms(Integer totalRooms) { this.totalRooms = totalRooms; }
    public void setAvailableRooms(Integer availableRooms) { this.availableRooms = availableRooms; }
}