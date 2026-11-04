package com.example.projectIntern.medicalrecord.repository;

import com.example.projectIntern.medicalrecord.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    boolean existsByAppointmentId(Long appointmentId);
    Optional<MedicalRecord> findByAppointmentId(Long appointmentId);
}