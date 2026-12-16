package com.example.hospital_management_system.invoice.service.impl;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceItemRequest;
import com.example.hospital_management_system.invoice.dto.request.DrugRequest;
import com.example.hospital_management_system.invoice.mapper.InvoiceItemMapper;
import com.example.hospital_management_system.invoice.model.Invoice;
import com.example.hospital_management_system.invoice.model.InvoiceItem;
import com.example.hospital_management_system.invoice.repository.InvoiceItemRepository;
import com.example.hospital_management_system.invoice.repository.InvoiceRepository;
import com.example.hospital_management_system.invoice.service.InvoiceItemService;
import com.example.hospital_management_system.pharmacy.model.Drug;
import com.example.hospital_management_system.pharmacy.model.Inventory;
import com.example.hospital_management_system.pharmacy.repository.DrugRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class InvoiceItemServiceImpl implements InvoiceItemService {

    private final InvoiceItemRepository invoiceItemRepository;
    private final InvoiceItemMapper invoiceItemMapper;
    private final DrugRepository drugRepository;
    private final InvoiceRepository invoiceRepository;

    public InvoiceItemServiceImpl(
            InvoiceItemRepository invoiceItemRepository,
            InvoiceItemMapper invoiceItemMapper,
            DrugRepository drugRepository,
            InvoiceRepository invoiceRepository) {

        this.invoiceItemRepository = invoiceItemRepository;
        this.invoiceItemMapper = invoiceItemMapper;
        this.drugRepository = drugRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    @Transactional
    public void create(Long id, CreateInvoiceItemRequest request)
            throws NotFoundException {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Invoice not found"));

        for (DrugRequest drugRequest : request.getDrugIds()) {

            Drug drug = drugRepository.findById(drugRequest.getDrugId())
                    .orElseThrow(() ->
                            new NotFoundException("Drug not found"));

            Inventory inventory = drug.getInventories().stream()
                    .findFirst()
                    .orElseThrow(() ->
                            new NotFoundException("Inventory not found"));

            Integer requestedQuantity = drugRequest.getQuantity();

            if (inventory.getQuantity() < requestedQuantity) {
                throw new IllegalArgumentException("Insufficient stock");
            }

            InvoiceItem invoiceItem =
                    invoiceItemMapper.toEntity(drugRequest);

            invoiceItem.setInvoice(invoice);
            invoiceItem.setDrug(drug);

            invoiceItem.setQuantity(requestedQuantity);
            invoiceItem.setUnitPrice(inventory.getSellingPrice());

            invoiceItem.setTotalPrice(
                    inventory.getSellingPrice().multiply(
                            BigDecimal.valueOf(requestedQuantity)
                    )
            );

            inventory.setQuantity(
                    inventory.getQuantity() - requestedQuantity
            );

            invoiceItemRepository.save(invoiceItem);
        }
    }
}

