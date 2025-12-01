package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "supplierdocuments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne
    private Supplier supplier;

    private  String documentType;

    private String fileurl; //when the supplier uploads any doc in the api it will be
                            // sent to ImageKit which stores the document and a url will be
                            // stored in db;

    private LocalDateTime expiryDate;

    private String status ;

    private LocalDateTime createdAt;

    private LocalDateTime uploadedAt;

    private LocalDateTime updatedAt;





}
