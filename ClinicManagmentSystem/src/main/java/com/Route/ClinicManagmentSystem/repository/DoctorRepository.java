package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    boolean existsByLicennseNumber(String licennseNumber);
}
