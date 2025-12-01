package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// This is a supplier-type user. It adds extra fields for supplier-specific data,
// which are stored in a separate table and linked to the main 'users' table.

// SupplierUser Table in Database will be the Join Of SupplierUser and User
// It will store both attributes of the Tables
@Entity
@Table(name = "supplier_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierUser extends User{


    @ManyToOne
    private Supplier supplier;

    private String firstName;
    private String lastName;

    // Many Supplier user can have multiple roles
    @ManyToMany
    private List<Role> roles;
}

