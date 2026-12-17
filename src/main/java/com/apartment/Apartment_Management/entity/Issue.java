package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.IssueCategory;
import jakarta.persistence.*;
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
@Table(name = "issue")
public class Issue
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "category",nullable = false)
    private IssueCategory category;

    @NotBlank
    @Column(name = "name",nullable = false)
    private String name;

    @NotBlank
    @Column(name = "description",nullable = false)
    private String description;

    @NotNull
    @Column(name = "importance_score",nullable = false)
    private int importanceScore;

}
