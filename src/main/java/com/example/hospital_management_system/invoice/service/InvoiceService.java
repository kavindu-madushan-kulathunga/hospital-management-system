package com.example.hospital_management_system.invoice.service;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceRequest;

public interface InvoiceService {

    void create(Long id , CreateInvoiceRequest request)throws NotFoundException;
}
