package com.avadi.police.dsr.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dsr_case_id", nullable = false)
    @JsonIgnore
    private DsrCase dsrCase;

    @Column(name = "registration_number", nullable = false, length = 50)
    private String registrationNumber;

    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;

    @Column(name = "make_model", length = 100)
    private String makeModel;
}
