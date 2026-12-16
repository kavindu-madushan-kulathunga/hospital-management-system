package com.example.hospital_management_system.invoice.mapper;

import com.example.hospital_management_system.invoice.dto.request.CreatePaymentRequest;
import com.example.hospital_management_system.invoice.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "id" , ignore = true)
    @Mapping(target = "paymentDate" , ignore = true)
    @Mapping(target = "invoice" , ignore = true)
    Payment toEntity(CreatePaymentRequest request);
}
