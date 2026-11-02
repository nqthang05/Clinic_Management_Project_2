package com.example.projectIntern.medicine.service;

import com.example.projectIntern.medicine.dto.MedicineRequestDTO;
import com.example.projectIntern.medicine.dto.MedicineResponseDTO;
import com.example.projectIntern.medicine.entity.Medicine;
import com.example.projectIntern.medicine.mapper.MedicineMapper;
import com.example.projectIntern.medicine.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;
    private final MedicineMapper medicineMapper;

    @Override
    public List<MedicineResponseDTO> getAllActiveMedicines() {
        return medicineRepository.findByIsActiveTrue()
                .stream()
                .map(medicineMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MedicineResponseDTO getMedicineById(Long id) {
        // Tạm thời dùng orElseThrow RuntimeException, lát nữa làm Global Exception ta sẽ thay bằng ResourceNotFoundException
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc với ID: " + id));
        return medicineMapper.toResponseDTO(medicine);
    }

    @Override
    public MedicineResponseDTO createMedicine(MedicineRequestDTO requestDTO) {
        Medicine medicine = medicineMapper.toEntity(requestDTO);
        medicine.setIsActive(true);
        medicine = medicineRepository.save(medicine);
        return medicineMapper.toResponseDTO(medicine);
    }

    @Override
    public MedicineResponseDTO updateMedicine(Long id, MedicineRequestDTO requestDTO) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc với ID: " + id));

        medicineMapper.updateEntityFromDTO(requestDTO, medicine);
        medicine = medicineRepository.save(medicine);
        return medicineMapper.toResponseDTO(medicine);
    }

    @Override
    public void deleteMedicine(Long id) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc với ID: " + id));
        medicine.setIsActive(false); // Xóa mềm
        medicineRepository.save(medicine);
    }
}