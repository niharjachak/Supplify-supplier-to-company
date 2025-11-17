package com.supplify.supplier_to_company.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    private UUID supplierId;

    @Column(unique = true)
    private String gstNumber;

    @Column(unique = true)
    private String panNumber;

    private String address;

    private String conctactPersonName;

    @Column(unique = true)
    private String contactEmail;

    @Column(unique = true)
    private String contactPhone;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;




}
