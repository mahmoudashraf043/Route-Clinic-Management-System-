package com.Route.ClinicManagmentSystem.serviceImpl;

import com.Route.ClinicManagmentSystem.dto.CreatePatientRequest;
import com.Route.ClinicManagmentSystem.enums.Role;
import com.Route.ClinicManagmentSystem.mapper.PatientMapper;
import com.Route.ClinicManagmentSystem.model.Patient;
import com.Route.ClinicManagmentSystem.repository.PatientRepository;
import com.Route.ClinicManagmentSystem.repository.UserRepository;
import com.Route.ClinicManagmentSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl  implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PatientMapper patientMapper;
    @Override
    public Patient registerPatient(CreatePatientRequest patientRequest) {

        if(userRepository.existsByEmail(patientRequest.getEmail())) {
            throw new RuntimeException("Patient with email " + patientRequest.getEmail() + " already exists");
        }

        Patient patient1 = patientMapper.toPatient(patientRequest);
        patient1.setActive(true);
        patient1.setRole(Role.Patient);
       return patientRepository.save(patient1);
    }
}
