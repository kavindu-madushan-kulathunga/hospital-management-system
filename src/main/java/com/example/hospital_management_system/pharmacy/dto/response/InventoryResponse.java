package com.example.hospital_management_system.pharmacy.dto.response;

import com.example.hospital_management_system.pharmacy.model.StockStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class InventoryResponse {

    private String drugName;
    private String batchNumber;
    private LocalDate expiryDate;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private Integer quantity;
    private Integer minimumStockLevel;
    private StockStatus stockStatus;

}
