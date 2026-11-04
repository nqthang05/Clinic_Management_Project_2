package com.example.projectIntern.medicalrecord.service;

import com.example.projectIntern.medicalrecord.dto.MedicalRecordRequestDTO;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordResponseDTO;
import java.util.List;

public interface MedicalRecordService {
    List<MedicalRecordResponseDTO> getAll();
    MedicalRecordResponseDTO getById(Long id);
    MedicalRecordResponseDTO create(MedicalRecordRequestDTO requestDTO);
    MedicalRecordResponseDTO update(Long id, MedicalRecordRequestDTO requestDTO);
}