package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

// This is a company-type user. It adds extra fields for company users,
// stored in a separate table and linked to the main 'users' table.

// CompanyUser Table in Database will be the Join Of CompanyUser and User
// It will store both attributes of the Tables

@Entity
@Table(name = "company_users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyUser extends User{

    @ManyToOne
    Company company;
    String fullName;
    @ManyToMany
    List<Role> roles;

}
