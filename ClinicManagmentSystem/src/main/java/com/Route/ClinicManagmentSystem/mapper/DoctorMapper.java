package com.Route.ClinicManagmentSystem.mapper;

import com.Route.ClinicManagmentSystem.dto.CreateDoctorRequest;
import com.Route.ClinicManagmentSystem.dto.CreateDoctorResponse;
import com.Route.ClinicManagmentSystem.model.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.springframework.util.RouteMatcher;

@Mapper(componentModel = "spring")
public interface DoctorMapper {


    public Doctor toDoctor(CreateDoctorRequest createDoctorRequest);

    public CreateDoctorRequest toCreateDoctorRequest(Doctor doctor);

    @Mapping(source = "specialty.id" , target = "specialtyId")
    @Mapping(source = "specialty.name" , target = "specialtyName")
    public CreateDoctorResponse  toCreateDoctorResponse(Doctor doctor);
}
