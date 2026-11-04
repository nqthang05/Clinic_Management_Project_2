package com.example.projectIntern.medicalrecord.controller;

import com.example.projectIntern.medicalrecord.dto.MedicalRecordRequestDTO;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordResponseDTO;
import com.example.projectIntern.medicalrecord.service.MedicalRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService service;

    @GetMapping
    public ResponseEntity<List<MedicalRecordResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<MedicalRecordResponseDTO> create(@Valid @RequestBody MedicalRecordRequestDTO requestDTO) {
        return new ResponseEntity<>(service.create(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecordResponseDTO> update(@PathVariable Long id, @Valid @RequestBody MedicalRecordRequestDTO requestDTO) {
        return ResponseEntity.ok(service.update(id, requestDTO));
    }
}