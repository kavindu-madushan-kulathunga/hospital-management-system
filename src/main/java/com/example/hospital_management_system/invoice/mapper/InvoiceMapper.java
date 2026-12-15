package com.example.hospital_management_system.invoice.mapper;

import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceRequest;
import com.example.hospital_management_system.invoice.model.Invoice;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    @Mapping(target = "issuedDate" , ignore = true)
    @Mapping(target = "invoiceNumber" , ignore = true)
    @Mapping(target = "patient" , ignore = true)
    @Mapping(target = "invoiceItems" , ignore = true)
    @Mapping(target = "payments" , ignore = true)
    Invoice toEntity(CreateInvoiceRequest request);
}
