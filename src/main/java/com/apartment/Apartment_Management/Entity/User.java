package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.UserRole;
import com.apartment.Apartment_Management.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "user")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @NotBlank
    @Column(name = "name",nullable = false)
    private String name;

    @NotBlank
    @Column(name = "phone_number",nullable = false)
    private String phoneNumber;

    @NotBlank
    @Column(name = "email", nullable = false,unique = true)
    @Email
    private String email;

    @NotBlank
    @Column(name = "password_hash", nullable = false)
    private  String passwordHash;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRole role;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private UserStatus status;
}
