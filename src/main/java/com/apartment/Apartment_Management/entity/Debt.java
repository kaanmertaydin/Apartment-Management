package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.DebtStatus;
import com.apartment.Apartment_Management.enums.DebtType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "debt")
public class Debt
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "flat_id",nullable = false)
    private Flat flat;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "distribution_id",nullable = false)
    private ExpenseDistribution distribution;

    @NotNull
    @Column(name = "due_date",nullable = false)
    private LocalDate dueDate;

    @NotNull
    @CreationTimestamp
    @Column(name = "period",nullable = false,updatable = false)
    private YearMonth period;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type",nullable = false)
    private DebtType type;

    @NotNull
    @Column(name = "amount",nullable = false,precision = 12, scale = 2)
    private BigDecimal amount;

    @NotNull
    @Column(name = "remaining_amount",nullable = false,precision = 12, scale = 2)
    private BigDecimal remainingAmount;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private DebtStatus status;




}
