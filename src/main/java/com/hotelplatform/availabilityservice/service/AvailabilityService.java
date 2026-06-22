package com.hotelplatform.availabilityservice.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hotelplatform.availabilityservice.dto.AvailabilityCheckResponse;
import com.hotelplatform.availabilityservice.dto.AvailabilityRequestDTO;
import com.hotelplatform.availabilityservice.dto.AvailabilityResponseDTO;
import com.hotelplatform.availabilityservice.entity.Availability;
import com.hotelplatform.availabilityservice.repository.AvailabilityRepository;

@Service
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    public List<AvailabilityResponseDTO> findAll() {
        return availabilityRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public AvailabilityResponseDTO findById(Long id) {
        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disponibilidad no encontrada con ID: " + id));

        return mapToResponseDTO(availability);
    }

    public AvailabilityResponseDTO save(AvailabilityRequestDTO requestDTO) {
        validateAvailableRooms(requestDTO);

        Availability availability = new Availability();

        availability.setHotelId(requestDTO.getHotelId());
        availability.setRoomType(requestDTO.getRoomType());
        availability.setAvailableDate(requestDTO.getAvailableDate());
        availability.setTotalRooms(requestDTO.getTotalRooms());
        availability.setAvailableRooms(requestDTO.getAvailableRooms());
        availability.setActive(true);

        Availability savedAvailability = availabilityRepository.save(availability);

        return mapToResponseDTO(savedAvailability);
    }

    public AvailabilityResponseDTO update(Long id, AvailabilityRequestDTO requestDTO) {
        validateAvailableRooms(requestDTO);

        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disponibilidad no encontrada con ID: " + id));

        availability.setHotelId(requestDTO.getHotelId());
        availability.setRoomType(requestDTO.getRoomType());
        availability.setAvailableDate(requestDTO.getAvailableDate());
        availability.setTotalRooms(requestDTO.getTotalRooms());
        availability.setAvailableRooms(requestDTO.getAvailableRooms());

        Availability updatedAvailability = availabilityRepository.save(availability);

        return mapToResponseDTO(updatedAvailability);
    }

    public void delete(Long id) {
        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disponibilidad no encontrada con ID: " + id));

        availability.setActive(false);
        availabilityRepository.save(availability);
    }

    private void validateAvailableRooms(AvailabilityRequestDTO requestDTO) {
        if (requestDTO.getAvailableRooms() > requestDTO.getTotalRooms()) {
            throw new IllegalArgumentException("Las habitaciones disponibles no pueden ser mayores al total de habitaciones");
        }
    }

    private AvailabilityResponseDTO mapToResponseDTO(Availability availability) {
        return new AvailabilityResponseDTO(
                availability.getId(),
                availability.getHotelId(),
                availability.getRoomType(),
                availability.getAvailableDate(),
                availability.getTotalRooms(),
                availability.getAvailableRooms(),
                availability.getActive()
        );
    }

    public AvailabilityCheckResponse checkAvailability(Long hotelId, String roomType, LocalDate date) {
    Availability availability = availabilityRepository
            .findByHotelIdAndRoomTypeAndAvailableDateAndActiveTrue(hotelId, roomType, date)
            .orElse(null);

    if (availability == null) {
        return new AvailabilityCheckResponse(false, 0, "No existe disponibilidad registrada.");
    }

    boolean available = availability.getAvailableRooms() > 0;

    return new AvailabilityCheckResponse(
            available,
            availability.getAvailableRooms(),
            available ? "Hay habitaciones disponibles." : "No hay habitaciones disponibles."
        );
    }
}