package com.example.projectIntern.patient.repository;

import com.example.projectIntern.patient.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByUserId(Long userId);
}