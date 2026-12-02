package com.Route.ClinicManagmentSystem.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Patient extends User{

    @Column(nullable = true)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false , length = 11)
    private String phoneNumber;

    @Column(nullable = false)
    private String address;

    @OneToMany
    private Set<Appointment> appointments = new HashSet<>();

    @OneToMany
    private Set<MedicalRecord> medicalRecords = new HashSet<>();

}
