package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "goods_receipt_line")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoodsReceiptLine {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    @ManyToOne
    GoodsReceipt goodsReceipt;
    @ManyToOne
    PurchaseOrderLine purchaseOrderLine;
    @OneToOne
    ShipmentLine shipmentLine;
    Double quantityReceived;
    Double quantityRejected;
    String reasonForRejection;
    String uom;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
