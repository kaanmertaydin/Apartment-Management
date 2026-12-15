package com.apartment.Apartment_Management.Entity;

import com.apartment.Apartment_Management.Enum.UserRole;
import com.apartment.Apartment_Management.Enum.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "users")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",updatable = false, nullable = false)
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

    @Column(name = "password_hash", nullable = false)
    private  String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private UserStatus status;
}
