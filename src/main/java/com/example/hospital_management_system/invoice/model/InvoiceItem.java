package com.example.hospital_management_system.invoice.model;

import com.example.hospital_management_system.pharmacy.model.Drug;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal unitPrice;
    private Integer quantity;
    private BigDecimal totalPrice;

    @ManyToOne
    @JoinColumn(name = "drug_id" , nullable = false)
    private Drug drug;

    @ManyToOne
    @JoinColumn(name = "invoice_id" , nullable = false)
    private Invoice invoice;

}
