package com.example.hospital_management_system.invoice.dto.request;

import com.example.hospital_management_system.invoice.model.Invoice;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateInvoiceItemRequest {

    @NotEmpty(message = "Drug id List required")
    @Valid
    private List<DrugRequest> drugIds;

//    @NotNull(message = "Invoice id required")
//    private Long invoiceId;


}
