package com.Route.ClinicManagmentSystem.mapper;

import com.Route.ClinicManagmentSystem.dto.CreatePatientRequest;
import com.Route.ClinicManagmentSystem.model.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    public Patient toPatient(CreatePatientRequest request);

    public CreatePatientRequest toCreatePatientRequest(Patient patient);
}
