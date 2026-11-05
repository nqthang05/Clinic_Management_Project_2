package com.example.projectIntern.medicalrecord.service;

import com.example.projectIntern.appointment.entity.Appointment;
import com.example.projectIntern.appointment.repository.AppointmentRepository;
import com.example.projectIntern.common.exception.AppException;
import com.example.projectIntern.common.exception.ErrorCode;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordRequestDTO;
import com.example.projectIntern.medicalrecord.dto.MedicalRecordResponseDTO;
import com.example.projectIntern.medicalrecord.entity.MedicalRecord;
import com.example.projectIntern.medicalrecord.mapper.MedicalRecordMapper;
import com.example.projectIntern.medicalrecord.repository.MedicalRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.example.projectIntern.common.response.PageResponse;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordMapper medicalRecordMapper;

    @Override
    public List<MedicalRecordResponseDTO> getAll() {
        return medicalRecordRepository.findAll().stream().map(medicalRecordMapper::toResponseDTO).collect(Collectors.toList());
    }

    @Override
    public MedicalRecordResponseDTO getById(Long id) {
        MedicalRecord record = medicalRecordRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.MEDICAL_RECORD_NOT_FOUND));
        return medicalRecordMapper.toResponseDTO(record);
    }

    @Override
    public MedicalRecordResponseDTO create(MedicalRecordRequestDTO requestDTO) {
        if (medicalRecordRepository.existsByAppointmentId(requestDTO.getAppointmentId())) throw new AppException(ErrorCode.MEDICAL_RECORD_EXISTED);
        Appointment app = appointmentRepository.findById(requestDTO.getAppointmentId()).orElseThrow(() -> new AppException(ErrorCode.APPOINTMENT_NOT_FOUND));

        MedicalRecord record = medicalRecordMapper.toEntity(requestDTO);
        record.setAppointment(app);
        record.setPatient(app.getPatient());
        record.setDoctor(app.getDoctor());

        return medicalRecordMapper.toResponseDTO(medicalRecordRepository.save(record));
    }

    @Override
    public MedicalRecordResponseDTO update(Long id, MedicalRecordRequestDTO requestDTO) {
        MedicalRecord record = medicalRecordRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.MEDICAL_RECORD_NOT_FOUND));
        medicalRecordMapper.updateEntityFromDTO(requestDTO, record);
        return medicalRecordMapper.toResponseDTO(medicalRecordRepository.save(record));
    }

    @Override
    public PageResponse<MedicalRecordResponseDTO> getMedicalRecordsPaging(int page, int size) {
        int pageNo = Math.max(page - 1, 0);
        Pageable pageable = PageRequest.of(pageNo, size, Sort.by("createdAt").descending());

        Page<MedicalRecord> recordPage = medicalRecordRepository.findAll(pageable);

        List<MedicalRecordResponseDTO> dtoList = recordPage.getContent().stream()
                .map(medicalRecordMapper::toResponseDTO)
                .collect(Collectors.toList());

        return PageResponse.<MedicalRecordResponseDTO>builder()
                .currentPage(page)
                .pageSize(size)
                .totalPages(recordPage.getTotalPages())
                .totalElements(recordPage.getTotalElements())
                .data(dtoList)
                .build();
    }
}