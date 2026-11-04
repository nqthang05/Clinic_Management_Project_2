package com.example.projectIntern.invoice.service;

import com.example.projectIntern.appointment.entity.Appointment;
import com.example.projectIntern.appointment.repository.AppointmentRepository;
import com.example.projectIntern.common.enums.InvoiceStatus;
import com.example.projectIntern.common.enums.PaymentMethod;
import com.example.projectIntern.invoice.dto.InvoiceResponseDTO;
import com.example.projectIntern.invoice.entity.Invoice;
import com.example.projectIntern.invoice.repository.InvoiceRepository;
import com.example.projectIntern.medicalrecord.entity.MedicalRecord;
import com.example.projectIntern.medicalrecord.repository.MedicalRecordRepository;
import com.example.projectIntern.prescription.entity.Prescription;
import com.example.projectIntern.prescription.entity.PrescriptionDetail;
import com.example.projectIntern.prescription.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final PrescriptionRepository prescriptionRepository;

    @Override
    public List<InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepository.findAll().stream().map(this::mapToRes).collect(Collectors.toList());
    }

    @Override
    public InvoiceResponseDTO getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));
        return mapToRes(invoice);
    }

    @Override
    public InvoiceResponseDTO generateInvoice(Long appointmentId) {
        if (invoiceRepository.existsByAppointmentId(appointmentId)) {
            throw new RuntimeException("Hóa đơn cho lịch hẹn này đã tồn tại!");
        }

        Appointment app = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Lịch hẹn không tồn tại!"));

        BigDecimal consultationFee = app.getDoctor().getConsultationFee();
        BigDecimal medicineFee = BigDecimal.ZERO;

        MedicalRecord record = medicalRecordRepository.findByAppointmentId(appointmentId).orElse(null);
        if (record != null) {
            Prescription prescription = prescriptionRepository.findByMedicalRecordId(record.getId()).orElse(null);
            if (prescription != null) {
                for (PrescriptionDetail detail : prescription.getDetails()) {
                    BigDecimal detailTotal = detail.getUnitPrice().multiply(new BigDecimal(detail.getQuantity()));
                    medicineFee = medicineFee.add(detailTotal);
                }
            }
        }

        Invoice invoice = new Invoice();
        invoice.setAppointment(app);
        invoice.setConsultationFee(consultationFee);
        invoice.setMedicineFee(medicineFee);
        invoice.setTotalAmount(consultationFee.add(medicineFee));
        invoice.setStatus(InvoiceStatus.UNPAID);

        return mapToRes(invoiceRepository.save(invoice));
    }

    @Override
    public InvoiceResponseDTO payInvoice(Long invoiceId, PaymentMethod paymentMethod) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));

        if(invoice.getStatus() == InvoiceStatus.PAID){
            throw new RuntimeException("Hóa đơn này đã được thanh toán rồi!");
        }

        invoice.setStatus(InvoiceStatus.PAID);
        invoice.setPaymentMethod(paymentMethod);
        invoice.setPaidAt(LocalDateTime.now());

        return mapToRes(invoiceRepository.save(invoice));
    }

    private InvoiceResponseDTO mapToRes(Invoice inv) {
        InvoiceResponseDTO res = new InvoiceResponseDTO();
        res.setId(inv.getId());
        res.setAppointmentId(inv.getAppointment().getId());
        res.setConsultationFee(inv.getConsultationFee());
        res.setMedicineFee(inv.getMedicineFee());
        res.setTotalAmount(inv.getTotalAmount());
        res.setStatus(inv.getStatus());
        res.setPaymentMethod(inv.getPaymentMethod());
        res.setPaidAt(inv.getPaidAt());
        return res;
    }
}