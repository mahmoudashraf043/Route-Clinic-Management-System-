package com.Route.ClinicManagmentSystem.serviceImpl;

import com.Route.ClinicManagmentSystem.dto.CreateDoctorRequest;
import com.Route.ClinicManagmentSystem.dto.CreateDoctorResponse;
import com.Route.ClinicManagmentSystem.enums.Role;
import com.Route.ClinicManagmentSystem.mapper.DoctorMapper;
import com.Route.ClinicManagmentSystem.model.Doctor;
import com.Route.ClinicManagmentSystem.model.Specialty;
import com.Route.ClinicManagmentSystem.repository.DoctorRepository;
import com.Route.ClinicManagmentSystem.repository.SpecialtyRepository;
import com.Route.ClinicManagmentSystem.repository.UserRepository;
import com.Route.ClinicManagmentSystem.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {


    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public CreateDoctorResponse createDoctor(CreateDoctorRequest doctorRequest) {


        if(userRepository.existsByEmail(doctorRequest.email())){
            throw new RuntimeException("Doctor with email " + doctorRequest.email() + " already exists");
        }

        if(doctorRepository.existsByLicennseNumber( doctorRequest.licensesNumber())){
            throw new RuntimeException("Liscense number " + doctorRequest.licensesNumber() + " already exists");
        }

        Specialty specialty = specialtyRepository.findById(doctorRequest.specialtyId())
                .orElseThrow(() -> new RuntimeException("Specialty with id " + doctorRequest.specialtyId() + " does not exist"));

        Doctor doctor = doctorMapper.toDoctor(doctorRequest);
        doctor.setActive(true);
        doctor.setRole(Role.Doctor);
        doctor.setSpecialty(specialty);

        Doctor savedDoctor =  doctorRepository.save(doctor);
        CreateDoctorResponse response = doctorMapper.toCreateDoctorResponse(savedDoctor);
        return response;
    }
}
