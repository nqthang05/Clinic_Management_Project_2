package com.example.projectIntern.appointment.service;

import com.example.projectIntern.appointment.dto.*;
import com.example.projectIntern.appointment.entity.Appointment;
import com.example.projectIntern.appointment.mapper.AppointmentMapper;
import com.example.projectIntern.appointment.repository.AppointmentRepository;
import com.example.projectIntern.common.enums.AppointmentStatus;
import com.example.projectIntern.common.exception.AppException;
import com.example.projectIntern.common.exception.ErrorCode;
import com.example.projectIntern.doctor.entity.Doctor;
import com.example.projectIntern.doctor.repository.DoctorRepository;
import com.example.projectIntern.patient.entity.Patient;
import com.example.projectIntern.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream().map(appointmentMapper::toResponseDTO).collect(Collectors.toList());
    }

    @Override
    public AppointmentResponseDTO getAppointmentById(Long id) {
        Appointment app = appointmentRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.APPOINTMENT_NOT_FOUND));
        return appointmentMapper.toResponseDTO(app);
    }

    @Override
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO) {
        Patient patient = patientRepository.findById(requestDTO.getPatientId()).orElseThrow(() -> new AppException(ErrorCode.PATIENT_NOT_FOUND));
        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId()).orElseThrow(() -> new AppException(ErrorCode.DOCTOR_NOT_FOUND));

        Appointment appointment = appointmentMapper.toEntity(requestDTO);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        if (requestDTO.getStatus() == null) appointment.setStatus(AppointmentStatus.PENDING);

        return appointmentMapper.toResponseDTO(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO requestDTO) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.APPOINTMENT_NOT_FOUND));

        if (!appointment.getPatient().getId().equals(requestDTO.getPatientId())) {
            Patient p = patientRepository.findById(requestDTO.getPatientId()).orElseThrow(() -> new AppException(ErrorCode.PATIENT_NOT_FOUND));
            appointment.setPatient(p);
        }
        if (!appointment.getDoctor().getId().equals(requestDTO.getDoctorId())) {
            Doctor d = doctorRepository.findById(requestDTO.getDoctorId()).orElseThrow(() -> new AppException(ErrorCode.DOCTOR_NOT_FOUND));
            appointment.setDoctor(d);
        }

        appointmentMapper.updateEntityFromDTO(requestDTO, appointment);
        return appointmentMapper.toResponseDTO(appointmentRepository.save(appointment));
    }
}