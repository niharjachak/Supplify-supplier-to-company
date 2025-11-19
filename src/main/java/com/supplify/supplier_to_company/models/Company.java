package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "company")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    String name;
    String legalName;
    String gstNumber;
    String registrationNumber;
    String companyType;
    String headQuarterAddress;
    String contactEmail;
    Long contactNumber;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

}

