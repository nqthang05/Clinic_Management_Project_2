package com.example.projectIntern.patient.service;

import com.example.projectIntern.patient.dto.PatientRequestDTO;
import com.example.projectIntern.patient.dto.PatientResponseDTO;
import com.example.projectIntern.patient.entity.Patient;
import com.example.projectIntern.patient.mapper.PatientMapper;
import com.example.projectIntern.patient.repository.PatientRepository;
import com.example.projectIntern.user.entity.User;
import com.example.projectIntern.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PatientMapper patientMapper;

    @Override
    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Bệnh nhân ID: " + id));
        return patientMapper.toResponseDTO(patient);
    }

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO requestDTO) {
        Patient patient = patientMapper.toEntity(requestDTO);

        if (requestDTO.getUserId() != null) {
            if (patientRepository.existsByUserId(requestDTO.getUserId())) {
                throw new RuntimeException("User này đã có hồ sơ Bệnh nhân!");
            }
            User user = userRepository.findById(requestDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy User ID: " + requestDTO.getUserId()));
            patient.setUser(user);
        }

        return patientMapper.toResponseDTO(patientRepository.save(patient));
    }

    @Override
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO requestDTO) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Bệnh nhân ID: " + id));

        patientMapper.updateEntityFromDTO(requestDTO, patient);
        return patientMapper.toResponseDTO(patientRepository.save(patient));
    }

    @Override
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy Bệnh nhân ID: " + id);
        }
        // Lưu ý: Bệnh nhân khi xóa sẽ bị xóa hẳn (Hard Delete) khỏi DB
        patientRepository.deleteById(id);
    }
}