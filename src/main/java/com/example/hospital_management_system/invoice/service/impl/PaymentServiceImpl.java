
package com.example.hospital_management_system.invoice.service.impl;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreatePaymentRequest;
import com.example.hospital_management_system.invoice.mapper.PaymentMapper;
import com.example.hospital_management_system.invoice.model.Invoice;
import com.example.hospital_management_system.invoice.model.Payment;
import com.example.hospital_management_system.invoice.model.PaymentStatus;
import com.example.hospital_management_system.invoice.repository.InvoiceRepository;
import com.example.hospital_management_system.invoice.repository.PaymentRepository;
import com.example.hospital_management_system.invoice.service.PaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentMapper paymentMapper;
    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;

    public PaymentServiceImpl(
            PaymentMapper paymentMapper,
            PaymentRepository paymentRepository,
            InvoiceRepository invoiceRepository
    ) {
        this.paymentMapper = paymentMapper;
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public void create(Long id, CreatePaymentRequest request) throws NotFoundException {

        Invoice invoice = invoiceRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Not found Invoice with given id")
        );

        if (invoice.getStatus() == PaymentStatus.PAID) {
            throw new IllegalArgumentException("Invoice is already paid");
        }

        BigDecimal totalAmount = invoice.getTotalAmount();

        BigDecimal totalPaid = invoice.getPayments()
                .stream()
                .map(Payment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal outstandingBalance = totalAmount.subtract(totalPaid);

        BigDecimal amountPaid = request.getAmountPaid();

        if (amountPaid == null || amountPaid.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }

        if (amountPaid.compareTo(outstandingBalance) > 0) {
            throw new IllegalArgumentException("Payment amount exceeds outstanding balance");
        }

        Payment payment = paymentMapper.toEntity(request);

        payment.setInvoice(invoice);

        paymentRepository.save(payment);

        BigDecimal updatedTotalPaid = totalPaid.add(amountPaid);

        if (updatedTotalPaid.compareTo(totalAmount) == 0) {
            invoice.setStatus(PaymentStatus.PAID);
        } else {
            invoice.setStatus(PaymentStatus.PARTIAL);
        }

        invoiceRepository.save(invoice);
    }
}
