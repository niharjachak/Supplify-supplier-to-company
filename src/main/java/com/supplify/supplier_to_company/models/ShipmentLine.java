package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import jdk.jfr.MemoryAddress;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "shipment_line")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentLine {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @ManyToOne
    Shipment shipment;

    @ManyToOne
    PurchaseOrderLine purchaseOrderLine;

    Double quantity;
    String uom;
    @ManyToOne
    Product product;
    LocalDate manufacturingDate;
    LocalDate expiryDate;

    LocalDateTime createdAt;
    LocalDateTime updatedAt;


}
