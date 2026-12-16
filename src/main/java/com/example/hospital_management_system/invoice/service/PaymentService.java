package com.example.hospital_management_system.invoice.service;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreatePaymentRequest;

public interface PaymentService {

    void create(Long id , CreatePaymentRequest request) throws NotFoundException;
}
