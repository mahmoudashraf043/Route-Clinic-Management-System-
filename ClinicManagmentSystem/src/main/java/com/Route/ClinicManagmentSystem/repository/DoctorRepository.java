package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
