package com.hotelplatform.availabilityservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotelplatform.availabilityservice.dto.AvailabilityCheckResponse;
import com.hotelplatform.availabilityservice.dto.AvailabilityRequestDTO;
import com.hotelplatform.availabilityservice.dto.AvailabilityResponseDTO;
import com.hotelplatform.availabilityservice.service.AvailabilityService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @GetMapping("/health")
    public String health() {
        return "Availability Service is running";
    }

    @GetMapping
    public List<AvailabilityResponseDTO> getAllAvailabilities() {
        return availabilityService.findAll();
    }

    @GetMapping("/{id}")
    public AvailabilityResponseDTO getAvailabilityById(@PathVariable Long id) {
        return availabilityService.findById(id);
    }

    @PostMapping
    public AvailabilityResponseDTO createAvailability(@Valid @RequestBody AvailabilityRequestDTO requestDTO) {
        return availabilityService.save(requestDTO);
    }

    @PutMapping("/{id}")
    public AvailabilityResponseDTO updateAvailability(@PathVariable Long id, @Valid @RequestBody AvailabilityRequestDTO requestDTO) {
        return availabilityService.update(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteAvailability(@PathVariable Long id) {
        availabilityService.delete(id);
        return "Disponibilidad desactivada correctamente";
    }

    @GetMapping("/check")
    public ResponseEntity<AvailabilityCheckResponse> checkAvailability(
            @RequestParam Long hotelId,
            @RequestParam String roomType,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(
                availabilityService.checkAvailability(hotelId, roomType, date)
        );
    }

}