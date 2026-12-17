package com.apartment.Apartment_Management.entity;

import com.apartment.Apartment_Management.enums.RequestStatus;
import com.apartment.Apartment_Management.enums.RequestUrgencyLevel;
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
@Table(name = "request")
public class Request
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "resident_id",nullable = false)
    private User resident;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staff_id",nullable = false)
    private User staff;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issue_id",nullable = false)
    private Issue issue;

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

    @Column(name = "imagePath")
    private String imagePath;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "urgency_level",nullable = false)
    private RequestUrgencyLevel urgencyLevel;

    @NotNull
    @Column(name = "priority_score",nullable = false)
    private double priorityScore;

    @NotNull
    @Column(name = "affected_count",nullable = false)
    private int affectedCount;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "finished_date")
    private LocalDate finishedDate;

    @Column(name = "resolution_note")
    private String resolutionNote;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private RequestStatus status;

}
