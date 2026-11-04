package com.example.projectIntern.prescription.controller;

import com.example.projectIntern.common.response.ApiResponse;
import com.example.projectIntern.prescription.dto.PrescriptionRequestDTO;
import com.example.projectIntern.prescription.dto.PrescriptionResponseDTO;
import com.example.projectIntern.prescription.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {
    private final PrescriptionService service;

    @GetMapping("/{id}")
    public ApiResponse<PrescriptionResponseDTO> getById(@PathVariable Long id) {
        return ApiResponse.<PrescriptionResponseDTO>builder().result(service.getPrescriptionById(id)).build();
    }

    @PostMapping
    public ApiResponse<PrescriptionResponseDTO> create(@Valid @RequestBody PrescriptionRequestDTO requestDTO) {
        return ApiResponse.<PrescriptionResponseDTO>builder().result(service.createPrescription(requestDTO)).build();
    }
}