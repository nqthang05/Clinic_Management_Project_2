package com.example.projectIntern.appointment.controller;

import com.example.projectIntern.appointment.dto.*;
import com.example.projectIntern.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService service;

    @GetMapping
    public ResponseEntity<List<AppointmentResponseDTO>> getAll() { return ResponseEntity.ok(service.getAllAppointments()); }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDTO> getById(@PathVariable Long id) { return ResponseEntity.ok(service.getAppointmentById(id)); }

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> create(@Valid @RequestBody AppointmentRequestDTO requestDTO) {
        return new ResponseEntity<>(service.createAppointment(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponseDTO> update(@PathVariable Long id, @Valid @RequestBody AppointmentRequestDTO requestDTO) {
        return ResponseEntity.ok(service.updateAppointment(id, requestDTO));
    }
}