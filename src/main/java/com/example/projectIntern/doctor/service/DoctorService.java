package com.example.projectIntern.doctor.service;

import com.example.projectIntern.doctor.dto.DoctorRequestDTO;
import com.example.projectIntern.doctor.dto.DoctorResponseDTO;
import java.util.List;

public interface DoctorService {
    List<DoctorResponseDTO> getAllActiveDoctors();
    DoctorResponseDTO getDoctorById(Long id);
    DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO);
    DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO);
    void deleteDoctor(Long id);
}