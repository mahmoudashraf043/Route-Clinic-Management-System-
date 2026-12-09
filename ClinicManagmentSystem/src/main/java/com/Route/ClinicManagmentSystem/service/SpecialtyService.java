package com.Route.ClinicManagmentSystem.service;

import com.Route.ClinicManagmentSystem.dto.SpecialtyRequest;
import com.Route.ClinicManagmentSystem.model.Specialty;

import java.util.List;

public interface SpecialtyService {

    SpecialtyRequest createSpecialty(SpecialtyRequest specialtyRequest);

    List<Specialty> getAllSpecialties();
}
