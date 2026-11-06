package com.example.projectIntern.appointment.repository;

import com.example.projectIntern.appointment.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    long countByAppointmentDate(LocalDate date);

//  Lấy lịch hẹn phân trang của RIÊNG Bác sĩ đó
    Page<Appointment> findByDoctorUserId(Long userId, Pageable pageable);
}