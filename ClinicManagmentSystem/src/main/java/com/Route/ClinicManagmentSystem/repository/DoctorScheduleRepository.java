package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule, Integer> {

}
