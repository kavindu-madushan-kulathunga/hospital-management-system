package com.example.hospital_management_system.invoice.service.impl;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceRequest;
import com.example.hospital_management_system.invoice.mapper.InvoiceMapper;
import com.example.hospital_management_system.invoice.model.Invoice;
import com.example.hospital_management_system.invoice.repository.InvoiceRepository;
import com.example.hospital_management_system.invoice.service.InvoiceService;
import com.example.hospital_management_system.patient.model.Patient;
import com.example.hospital_management_system.patient.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceMapper invoiceMapper;
    private final PatientRepository patientRepository;

    public InvoiceServiceImpl(InvoiceRepository invoiceRepository , InvoiceMapper invoiceMapper , PatientRepository patientRepository){
        this.invoiceRepository = invoiceRepository;
        this.invoiceMapper = invoiceMapper;
        this.patientRepository = patientRepository;
    }

    @Override
    public void create(Long id, CreateInvoiceRequest request) throws NotFoundException {

        Patient patient = patientRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Not found patient with id")
        );

        Invoice invoice = invoiceMapper.toEntity(request);

        invoice.setPatient(patient);

        invoice = invoiceRepository.save(invoice);

        String invoiceNumber = String.format("INV-%06d" , invoice.getId());

        invoice.setInvoiceNumber(invoiceNumber);

        invoiceRepository.save(invoice);


    }
}
