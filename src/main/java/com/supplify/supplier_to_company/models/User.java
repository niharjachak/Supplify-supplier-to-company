package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

// This is the main user class. All kinds of users share these common fields,
// and these fields are stored in the main 'users' table in the database.
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor

@Inheritance(strategy = InheritanceType.JOINED)
public  class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    @Column(unique = true)
    protected String email;

    protected String phoneNumber;

    protected String status;

    protected LocalDateTime createdAt;

    protected LocalDateTime updatedAt;

}
