package com.example.hospital_management_system.invoice.controller;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreatePaymentRequest;
import com.example.hospital_management_system.invoice.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping(value = "/invoices/{invoiceId}/payments")
    public void createPayment(@PathVariable("invoiceId") Long id , @RequestBody @Valid CreatePaymentRequest request)throws NotFoundException{
        paymentService.create(id , request);

    }
}
