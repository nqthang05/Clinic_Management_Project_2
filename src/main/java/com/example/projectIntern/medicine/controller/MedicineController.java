package com.example.projectIntern.medicine.controller;

import com.example.projectIntern.common.response.ApiResponse;
import com.example.projectIntern.medicine.dto.MedicineRequestDTO;
import com.example.projectIntern.medicine.dto.MedicineResponseDTO;
import com.example.projectIntern.medicine.service.MedicineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/medicines")
@RequiredArgsConstructor
public class MedicineController {
    private final MedicineService medicineService;

    @GetMapping
    public ApiResponse<List<MedicineResponseDTO>> getAllMedicines() {
        return ApiResponse.<List<MedicineResponseDTO>>builder().result(medicineService.getAllActiveMedicines()).build();
    }

    @GetMapping("/{id}")
    public ApiResponse<MedicineResponseDTO> getMedicineById(@PathVariable Long id) {
        return ApiResponse.<MedicineResponseDTO>builder().result(medicineService.getMedicineById(id)).build();
    }

    @PostMapping
    public ApiResponse<MedicineResponseDTO> createMedicine(@Valid @RequestBody MedicineRequestDTO requestDTO) {
        return ApiResponse.<MedicineResponseDTO>builder().result(medicineService.createMedicine(requestDTO)).build();
    }

    @PutMapping("/{id}")
    public ApiResponse<MedicineResponseDTO> updateMedicine(@PathVariable Long id, @Valid @RequestBody MedicineRequestDTO requestDTO) {
        return ApiResponse.<MedicineResponseDTO>builder().result(medicineService.updateMedicine(id, requestDTO)).build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ApiResponse.<String>builder().result("Xóa thuốc thành công").build();
    }
}