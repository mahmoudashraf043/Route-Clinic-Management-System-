package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface SpecialtyRepository extends JpaRepository<Specialty,Long> {

    boolean existsSpecialtyByName(@Param("name") String  name);
}
