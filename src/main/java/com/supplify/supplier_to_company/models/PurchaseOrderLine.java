package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "purchaseorderline")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @ManyToOne
    PurchaseOrder purchaseOrder;

    @ManyToOne
    Product product;

    Double quantity;
    String uom;
    Double unitPrice;
    Double totalPrice;
    Double gst;
    @OneToMany
    List<DeliverySchedule> deliverySchedules;

    @OneToMany
    List<WorkNote> workNotes ;

}

