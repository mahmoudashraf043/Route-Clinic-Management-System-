package com.Route.ClinicManagmentSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Doctor extends User{

    @Column(nullable = false , unique = true)
    private String licensesNumber;

    @Column(nullable = false)
    private BigDecimal ConsultationFee;

    @Column(nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "specialty_id")
    private Specialty specialty;

    @ManyToOne
    @JoinColumn(name = "doctorSchedule_id")
    private DoctorSchedule doctorSchedule;

    @OneToMany
    private Set<Appointment> appointments = new HashSet<>();

}
