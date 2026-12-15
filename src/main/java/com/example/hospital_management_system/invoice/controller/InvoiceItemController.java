package com.example.hospital_management_system.invoice.controller;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceItemRequest;
import com.example.hospital_management_system.invoice.service.InvoiceItemService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class InvoiceItemController {

    private final InvoiceItemService invoiceItemService;

    public InvoiceItemController(InvoiceItemService invoiceItemService){
        this.invoiceItemService = invoiceItemService;
    }

    @PostMapping(value = "/invoices/{invoiceId}/items")
    public void createInvoiceItem(@PathVariable("invoiceId") Long id , @RequestBody @Valid CreateInvoiceItemRequest request)throws NotFoundException{

        invoiceItemService.create(id , request);
    }
}
