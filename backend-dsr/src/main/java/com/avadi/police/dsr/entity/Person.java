package com.avadi.police.dsr.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "persons")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dsr_case_id", nullable = false)
    @JsonIgnore
    private DsrCase dsrCase;

    @Enumerated(EnumType.STRING)
    @Column(name = "person_type", nullable = false)
    private PersonType personType;

    @Column(nullable = false, length = 150)
    private String name;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(name = "father_husband_name", length = 150)
    private String fatherHusbandName;

    @Column(length = 100)
    private String caste;

    @Column(length = 100)
    private String education;

    @Column(length = 100)
    private String occupation;

    // Default acc/crime fields
    @Column(name = "involved_cases", columnDefinition = "TEXT")
    private String involvedCases;

    @Column(name = "is_hs")
    private Boolean isHs;

    @Column(name = "hs_no_year", length = 100)
    private String hsNoYear;

    @Column(name = "photo_url")
    private String photoUrl;

    // Missing person specific fields
    @Column(name = "missing_since")
    private LocalDate missingSince;

    @Column(name = "identity_marks", columnDefinition = "TEXT")
    private String identityMarks;

    @Column(length = 50)
    private String height;

    @Column(length = 100)
    private String complexion;

    @Column(name = "worn_dress", columnDefinition = "TEXT")
    private String wornDress;
}
