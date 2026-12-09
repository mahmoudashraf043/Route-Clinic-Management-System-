package com.Route.ClinicManagmentSystem.service;

import com.Route.ClinicManagmentSystem.dto.CreatePatientRequest;
import com.Route.ClinicManagmentSystem.model.Patient;
import jakarta.validation.Valid;

public interface PatientService {
    Patient registerPatient(@Valid CreatePatientRequest patient);
}
