package com.example.projectIntern.appointment.controller;

import com.example.projectIntern.appointment.dto.*;
import com.example.projectIntern.appointment.service.AppointmentService;
import com.example.projectIntern.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService service;

    @GetMapping
    public ApiResponse<List<AppointmentResponseDTO>> getAll() {
        return ApiResponse.<List<AppointmentResponseDTO>>builder().result(service.getAllAppointments()).build();
    }

    @GetMapping("/{id}")
    public ApiResponse<AppointmentResponseDTO> getById(@PathVariable Long id) {
        return ApiResponse.<AppointmentResponseDTO>builder().result(service.getAppointmentById(id)).build();
    }

    @PostMapping
    public ApiResponse<AppointmentResponseDTO> create(@Valid @RequestBody AppointmentRequestDTO requestDTO) {
        return ApiResponse.<AppointmentResponseDTO>builder().result(service.createAppointment(requestDTO)).build();
    }

    @PutMapping("/{id}")
    public ApiResponse<AppointmentResponseDTO> update(@PathVariable Long id, @Valid @RequestBody AppointmentRequestDTO requestDTO) {
        return ApiResponse.<AppointmentResponseDTO>builder().result(service.updateAppointment(id, requestDTO)).build();
    }
}