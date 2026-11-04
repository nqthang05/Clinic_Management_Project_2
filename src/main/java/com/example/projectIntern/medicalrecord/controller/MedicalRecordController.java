package com.example.projectIntern.medicalrecord.controller;

import com.example.projectIntern.common.response.ApiResponse;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordRequestDTO;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordResponseDTO;
import com.example.projectIntern.medicalrecord.service.MedicalRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {
    private final MedicalRecordService service;

    @GetMapping
    public ApiResponse<List<MedicalRecordResponseDTO>> getAll() {
        return ApiResponse.<List<MedicalRecordResponseDTO>>builder().result(service.getAll()).build();
    }

    @GetMapping("/{id}")
    public ApiResponse<MedicalRecordResponseDTO> getById(@PathVariable Long id) {
        return ApiResponse.<MedicalRecordResponseDTO>builder().result(service.getById(id)).build();
    }

    @PostMapping
    public ApiResponse<MedicalRecordResponseDTO> create(@Valid @RequestBody MedicalRecordRequestDTO requestDTO) {
        return ApiResponse.<MedicalRecordResponseDTO>builder().result(service.create(requestDTO)).build();
    }

    @PutMapping("/{id}")
    public ApiResponse<MedicalRecordResponseDTO> update(@PathVariable Long id, @Valid @RequestBody MedicalRecordRequestDTO requestDTO) {
        return ApiResponse.<MedicalRecordResponseDTO>builder().result(service.update(id, requestDTO)).build();
    }
}