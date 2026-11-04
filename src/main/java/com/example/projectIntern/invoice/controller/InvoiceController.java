package com.example.projectIntern.invoice.controller;

import com.example.projectIntern.common.enums.PaymentMethod;
import com.example.projectIntern.invoice.dto.InvoiceResponseDTO;
import com.example.projectIntern.invoice.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService service;

    @GetMapping
    public ResponseEntity<List<InvoiceResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllInvoices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getInvoiceById(id));
    }

    // Endpoint tạo hóa đơn tự động dựa vào Lịch hẹn ID
    @PostMapping("/generate/{appointmentId}")
    public ResponseEntity<InvoiceResponseDTO> generateInvoice(@PathVariable Long appointmentId) {
        return new ResponseEntity<>(service.generateInvoice(appointmentId), HttpStatus.CREATED);
    }

    // Endpoint thanh toán hóa đơn
    @PutMapping("/{id}/pay")
    public ResponseEntity<InvoiceResponseDTO> payInvoice(@PathVariable Long id, @RequestParam PaymentMethod method) {
        return ResponseEntity.ok(service.payInvoice(id, method));
    }
}