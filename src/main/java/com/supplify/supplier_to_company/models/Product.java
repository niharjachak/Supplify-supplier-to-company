package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

// SKU stock keeping unit -- it is a unique alphanumeric code
// a retailer assigns to its products to manage inventory

@Entity
@Table(name = "product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id ;

    @ManyToOne
    private Supplier supplier;

    private String productName;

    private String description;

    private String uom;  // unit of measurement

    private String basePrice;

    private String availableQuantity;

    private String leadTimeDays;   // time req by supplier to deliver product after receiving PO

    private String isActive;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
