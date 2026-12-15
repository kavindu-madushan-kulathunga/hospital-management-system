package com.example.hospital_management_system.invoice.service;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceItemRequest;

public interface InvoiceItemService {

    void create(Long id , CreateInvoiceItemRequest request) throws NotFoundException;
}
