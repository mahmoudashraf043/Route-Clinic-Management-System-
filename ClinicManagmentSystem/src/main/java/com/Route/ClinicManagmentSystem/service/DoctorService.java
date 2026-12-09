package com.Route.ClinicManagmentSystem.service;

import com.Route.ClinicManagmentSystem.dto.CreateDoctorRequest;
import com.Route.ClinicManagmentSystem.dto.CreateDoctorResponse;
import com.Route.ClinicManagmentSystem.model.Doctor;

public interface DoctorService {
    CreateDoctorResponse createDoctor(CreateDoctorRequest doctorRequest);
}
