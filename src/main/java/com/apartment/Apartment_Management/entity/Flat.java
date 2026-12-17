package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.FlatType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "flat")
public class Flat
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @NotNull
    @Column(name = "floor", nullable = false)
    private int floor;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private FlatType type;

    @NotNull
    @Column(name = "land_share",nullable = false)
    private BigDecimal landShare;
}
