package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "supplier_user")
public class SupplierUser extends User{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @ManyToOne
    Supplier supplier;

    String firstName;
    String lastName;
    @Column(unique = true)
    String email;

    @Column(unique = true)
    Long phoneNumber;

    // A Supplier user can have multiple roles
    @OneToMany
    List<Role> roles;

    String status;

    LocalDateTime createdAt;

    LocalDateTime updatedAt;
}

