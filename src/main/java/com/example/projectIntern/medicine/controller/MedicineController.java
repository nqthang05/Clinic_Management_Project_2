package com.example.projectIntern.medicine.controller;

import com.example.projectIntern.medicine.dto.MedicineRequestDTO;
import com.example.projectIntern.medicine.dto.MedicineResponseDTO;
import com.example.projectIntern.medicine.service.MedicineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    // TODO: Phân quyền - Admin, Doctor, Receptionist đều được xem
    @GetMapping
    public ResponseEntity<List<MedicineResponseDTO>> getAllMedicines() {
        return ResponseEntity.ok(medicineService.getAllActiveMedicines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> getMedicineById(@PathVariable Long id) {
        return ResponseEntity.ok(medicineService.getMedicineById(id));
    }

    // TODO: Phân quyền - Chỉ Admin mới được thêm
    @PostMapping
    public ResponseEntity<MedicineResponseDTO> createMedicine(@Valid @RequestBody MedicineRequestDTO requestDTO) {
        return new ResponseEntity<>(medicineService.createMedicine(requestDTO), HttpStatus.CREATED);
    }

    // TODO: Phân quyền - Chỉ Admin mới được sửa
    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> updateMedicine(@PathVariable Long id,
                                                              @Valid @RequestBody MedicineRequestDTO requestDTO) {
        return ResponseEntity.ok(medicineService.updateMedicine(id, requestDTO));
    }

    // TODO: Phân quyền - Chỉ Admin mới được xóa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}