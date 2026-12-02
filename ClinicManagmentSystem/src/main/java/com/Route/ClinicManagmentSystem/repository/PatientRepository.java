package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
