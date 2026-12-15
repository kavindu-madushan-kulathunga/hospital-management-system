package com.example.hospital_management_system.invoice.controller;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceRequest;
import com.example.hospital_management_system.invoice.service.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService){
        this.invoiceService = invoiceService;
    }

    @PostMapping("/invoices/{patientId}")
    public void createInvoice(@PathVariable("patientId") Long id , @RequestBody @Valid CreateInvoiceRequest request)throws NotFoundException{
        invoiceService.create(id , request);
    }
}
