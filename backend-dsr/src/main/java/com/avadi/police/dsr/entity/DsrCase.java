package com.avadi.police.dsr.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "dsr_cases")
public class DsrCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_number", unique = true, nullable = false, length = 100)
    private String caseNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CaseCategory category;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "station_id", nullable = false)
    private Location station;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "report_date", nullable = false)
    private LocalDate reportDate;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String gist;

    @Column(length = 50)
    private String status = "SUBMITTED";

    @Column(name = "section_of_law")
    private String sectionOfLaw;

    @Column(name = "head")
    private String head;

    @Column(name = "date_of_occurrence")
    private LocalDate dateOfOccurrence;

    @Column(name = "date_of_report")
    private LocalDate dateOfReport;

    @Column(name = "scene_of_crime")
    private String sceneOfCrime;

    @Column(name = "io_name")
    private String ioName;

    @Column(name = "io_contact")
    private String ioContact;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "property_lost_details", columnDefinition = "TEXT")
    private String propertyLostDetails;

    @Column(name = "property_lost_rs")
    private Double propertyLostRs;

    @Column(name = "property_recovered_details", columnDefinition = "TEXT")
    private String propertyRecoveredDetails;

    @Column(name = "property_recovered_rs")
    private Double propertyRecoveredRs;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "dsrCase", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Person> persons;

    @OneToMany(mappedBy = "dsrCase", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Property> properties;

    @OneToMany(mappedBy = "dsrCase", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehicle> vehicles;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
