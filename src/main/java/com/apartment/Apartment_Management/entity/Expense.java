package com.apartment.Apartment_Management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "expense")
public class Expense
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id",nullable = false)
    private ExpenseCategory category;

    @NotNull
    @Column(name = "amount",nullable = false,precision = 12, scale = 2)
    private BigDecimal amount;

    @NotNull
    @CreationTimestamp
    @Column(name = "expense_date",nullable = false)
    private LocalDate expenseDate;

    @NotBlank
    @Column(name = "description",nullable = false)
    private String description;

    @NotBlank
    @Column(name = "document_path",nullable = false)
    private String documentPath;
}
