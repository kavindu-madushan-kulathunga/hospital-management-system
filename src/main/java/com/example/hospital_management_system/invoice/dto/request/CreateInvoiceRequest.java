package com.example.hospital_management_system.invoice.dto.request;

import com.example.hospital_management_system.invoice.model.PaymentStatus;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateInvoiceRequest {

    @NotNull(message = "Service charge required")
    private Double serviceCharge;

    @NotNull(message = "Subtotal amount required")
    private Double subtotalAmount;

    @NotNull(message = "Discount amount required")
    private Double discountAmount;

    @NotNull(message = "Total amount required")
    private Double totalAmount;

    @NotNull(message = "Payment status required")
    private PaymentStatus status;
}
