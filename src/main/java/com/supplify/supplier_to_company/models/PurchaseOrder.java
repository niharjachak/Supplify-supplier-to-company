package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "purchase_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID purchaseOrderId;

    @Column(unique = true)
    private String poNumber;

    @ManyToOne
    private Supplier supplier;

    private String status;

    private LocalDate issuedDate;

    private LocalDate expectedDeliveryDate;

    private Double totalAmount;

    private String currency;

    private String paymentForm;

    private String incoterm;

    @ManyToOne
    private CompanyUser createdBy;  // company employee

    @ManyToOne
    private CompanyUser approvedBy;

    @OneToMany
    private List<Document> additionalDocuments;

    @OneToMany
    private List<WorkNote> workNotes;




}
