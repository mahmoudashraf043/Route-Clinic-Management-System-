package com.Route.ClinicManagmentSystem.controller;

import com.Route.ClinicManagmentSystem.dto.CreatePatientRequest;
import com.Route.ClinicManagmentSystem.model.Patient;
import com.Route.ClinicManagmentSystem.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/register")
    public Patient registerPatient(@Valid @RequestBody CreatePatientRequest patient) {
        return patientService.registerPatient(patient);
    }


}
