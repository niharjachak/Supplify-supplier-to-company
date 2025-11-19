package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import jdk.jfr.MemoryAddress;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "invoice_lines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceLine {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @ManyToOne
    Invoice invoice;

    @ManyToOne
    PurchaseOrderLine purchaseOrderLine;

    @OneToOne
    ShipmentLine shipmentLine;

    @OneToOne
    GoodsReceipt goodsReceipt;

    Double quantityInvoice;
    Double unitPrice;
    Double discount;
    Double tax;
    Double totalAmount;
    String uom;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
