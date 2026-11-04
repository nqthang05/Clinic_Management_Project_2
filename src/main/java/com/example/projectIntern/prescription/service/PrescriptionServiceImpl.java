package com.example.projectIntern.prescription.service;

import com.example.projectIntern.common.exception.AppException;
import com.example.projectIntern.common.exception.ErrorCode;
import com.example.projectIntern.medicalrecord.entity.MedicalRecord;
import com.example.projectIntern.medicalrecord.repository.MedicalRecordRepository;
import com.example.projectIntern.medicine.entity.Medicine;
import com.example.projectIntern.medicine.repository.MedicineRepository;
import com.example.projectIntern.prescription.dto.PrescriptionDetailRequestDTO;
import com.example.projectIntern.prescription.dto.PrescriptionRequestDTO;
import com.example.projectIntern.prescription.dto.PrescriptionResponseDTO;
import com.example.projectIntern.prescription.entity.Prescription;
import com.example.projectIntern.prescription.entity.PrescriptionDetail;
import com.example.projectIntern.prescription.mapper.PrescriptionMapper;
import com.example.projectIntern.prescription.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final MedicineRepository medicineRepository;
    private final PrescriptionMapper prescriptionMapper;

    @Override
    public PrescriptionResponseDTO getPrescriptionById(Long id) {
        Prescription p = prescriptionRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRESCRIPTION_NOT_FOUND));
        return prescriptionMapper.toResponseDTO(p);
    }

    @Override
    @Transactional
    public PrescriptionResponseDTO createPrescription(PrescriptionRequestDTO requestDTO) {
        if(prescriptionRepository.existsByMedicalRecordId(requestDTO.getMedicalRecordId())) throw new AppException(ErrorCode.PRESCRIPTION_EXISTED);
        MedicalRecord record = medicalRecordRepository.findById(requestDTO.getMedicalRecordId()).orElseThrow(() -> new AppException(ErrorCode.MEDICAL_RECORD_NOT_FOUND));

        Prescription prescription = new Prescription();
        prescription.setMedicalRecord(record);
        prescription.setInstructions(requestDTO.getInstructions());

        List<PrescriptionDetail> details = new ArrayList<>();

        for (PrescriptionDetailRequestDTO item : requestDTO.getDetails()) {
            Medicine medicine = medicineRepository.findById(item.getMedicineId()).orElseThrow(() -> new AppException(ErrorCode.MEDICINE_NOT_FOUND));

            if (medicine.getStockQuantity() < item.getQuantity()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK);
            }
            medicine.setStockQuantity(medicine.getStockQuantity() - item.getQuantity());
            medicineRepository.save(medicine);

            PrescriptionDetail detail = new PrescriptionDetail();
            detail.setPrescription(prescription);
            detail.setMedicine(medicine);
            detail.setQuantity(item.getQuantity());
            detail.setDosage(item.getDosage());
            detail.setDurationDays(item.getDurationDays());
            detail.setUnitPrice(medicine.getPrice());

            details.add(detail);
        }

        prescription.setDetails(details);
        return prescriptionMapper.toResponseDTO(prescriptionRepository.save(prescription));
    }
}