package com.example.projectIntern.doctor.service;

import com.example.projectIntern.doctor.dto.DoctorRequestDTO;
import com.example.projectIntern.doctor.dto.DoctorResponseDTO;
import com.example.projectIntern.doctor.entity.Doctor;
import com.example.projectIntern.doctor.mapper.DoctorMapper;
import com.example.projectIntern.doctor.repository.DoctorRepository;
import com.example.projectIntern.user.entity.User;
import com.example.projectIntern.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public List<DoctorResponseDTO> getAllActiveDoctors() {
        return doctorRepository.findByIsActiveTrue()
                .stream()
                .map(doctorMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorResponseDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Hồ sơ bác sĩ ID: " + id));
        return doctorMapper.toResponseDTO(doctor);
    }

    @Override
    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {
        if (doctorRepository.existsByUserId(requestDTO.getUserId())) {
            throw new RuntimeException("User này đã có hồ sơ Bác sĩ!");
        }

        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User ID: " + requestDTO.getUserId()));

        if (!user.getRole().getName().equals("ROLE_DOCTOR")) {
            throw new RuntimeException("User này không có quyền Bác sĩ!");
        }

        Doctor doctor = doctorMapper.toEntity(requestDTO);
        doctor.setUser(user);
        doctor.setIsActive(true);

        return doctorMapper.toResponseDTO(doctorRepository.save(doctor));
    }

    @Override
    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Hồ sơ bác sĩ ID: " + id));

        doctorMapper.updateEntityFromDTO(requestDTO, doctor);
        return doctorMapper.toResponseDTO(doctorRepository.save(doctor));
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Hồ sơ bác sĩ ID: " + id));
        doctor.setIsActive(false); // Xóa mềm
        doctorRepository.save(doctor);
    }
}