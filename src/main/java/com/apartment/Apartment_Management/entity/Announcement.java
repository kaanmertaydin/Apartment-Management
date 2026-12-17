package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.AnnouncementType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "announcement")
public class Announcement
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "admin_id",nullable = false)
    private User admin;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type",nullable = false)
    private AnnouncementType type;

    @NotNull
    @Column(name = "importance_level", nullable = false)
    private int importanceLevel;

    @NotBlank
    @Column(name = "title",nullable = false)
    private String title;

    @NotBlank
    @Column(name = "description",nullable = false)
    private String description;

    @NotNull
    @CreationTimestamp
    @Column(name = "publish_date",nullable = false,updatable = false)
    private LocalDate publishDate;

}
