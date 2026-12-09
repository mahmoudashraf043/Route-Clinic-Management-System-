package com.Route.ClinicManagmentSystem.mapper;

import com.Route.ClinicManagmentSystem.dto.SpecialtyRequest;
import com.Route.ClinicManagmentSystem.dto.SpecialtyResponse;
import com.Route.ClinicManagmentSystem.model.Specialty;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpecialtyMapper {

    public SpecialtyRequest toResponse(Specialty specialty);

    public Specialty toModel(SpecialtyRequest specialtyRequest);


}
