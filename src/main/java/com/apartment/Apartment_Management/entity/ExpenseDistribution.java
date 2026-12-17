package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.ExpenseDistributionMethod;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "expense_destribution")
public class ExpenseDistribution
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "expense_id",nullable = false)
    private Expense expense;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "method",nullable = false)
    private ExpenseDistributionMethod method;
}
