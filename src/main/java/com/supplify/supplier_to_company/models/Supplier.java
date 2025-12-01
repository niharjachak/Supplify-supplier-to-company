package com.supplify.supplier_to_company.models;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "supplier")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String supplierName;
    @Column(unique = true)
    private String gstNumber;
    @Column(unique = true)
    private String panNumber;
    private String address;
    private String contactPersonName;
    @Column(unique = true)
    private String contactEmail;
    @Column(unique = true)
    private String contactPhone;
    private String status;
    private  String reviewStatus;
    private Boolean isActive;
    private String country;
    private String industryCategory;
    private String businessType;
    private Integer yearOfEstablishment;
    private Integer numberOfEmployees;

    //Banking
    private String bankAccountNumber;
    private String ifscOrSwift;
    private String bankName;
    private String branchAddress;

    //AdditionalInformation
    private String shippingCapabilities;
    private String paymentTerms;
    private String annualRevenueRange;
    @Column(unique = true)
    private String referenceID;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
