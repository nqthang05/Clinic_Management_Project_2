package com.example.projectIntern.doctor.controller;

import com.example.projectIntern.common.response.ApiResponse;
import com.example.projectIntern.doctor.dto.DoctorRequestDTO;
import com.example.projectIntern.doctor.dto.DoctorResponseDTO;
import com.example.projectIntern.doctor.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping
    public ApiResponse<List<DoctorResponseDTO>> getAllDoctors() {
        return ApiResponse.<List<DoctorResponseDTO>>builder().result(doctorService.getAllActiveDoctors()).build();
    }

    @GetMapping("/{id}")
    public ApiResponse<DoctorResponseDTO> getDoctorById(@PathVariable Long id) {
        return ApiResponse.<DoctorResponseDTO>builder().result(doctorService.getDoctorById(id)).build();
    }

    @PostMapping
    public ApiResponse<DoctorResponseDTO> createDoctor(@Valid @RequestBody DoctorRequestDTO requestDTO) {
        return ApiResponse.<DoctorResponseDTO>builder().result(doctorService.createDoctor(requestDTO)).build();
    }

    @PutMapping("/{id}")
    public ApiResponse<DoctorResponseDTO> updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorRequestDTO requestDTO) {
        return ApiResponse.<DoctorResponseDTO>builder().result(doctorService.updateDoctor(id, requestDTO)).build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ApiResponse.<String>builder().result("Xóa bác sĩ thành công").build();
    }
}