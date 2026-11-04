package com.example.projectIntern.appointment.service;
import com.example.projectIntern.appointment.dto.*;
import java.util.List;

public interface AppointmentService {
    List<AppointmentResponseDTO> getAllAppointments();
    AppointmentResponseDTO getAppointmentById(Long id);
    AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO);
    AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO requestDTO);
}