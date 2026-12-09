package com.Route.ClinicManagmentSystem.serviceImpl;

import com.Route.ClinicManagmentSystem.dto.SpecialtyRequest;
import com.Route.ClinicManagmentSystem.mapper.SpecialtyMapper;
import com.Route.ClinicManagmentSystem.model.Specialty;
import com.Route.ClinicManagmentSystem.repository.SpecialtyRepository;
import com.Route.ClinicManagmentSystem.service.SpecialtyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository specialtyRepository;
    private final SpecialtyMapper specialtyMapper ;


    @Override
    public SpecialtyRequest createSpecialty(SpecialtyRequest specialtyRequest) {


        if(specialtyRepository.existsSpecialtyByName( specialtyRequest.name())){
            throw new RuntimeException("Specialty with name " + specialtyRequest.name() + " already exists");
        }
        Specialty specialty1 = specialtyMapper.toModel(specialtyRequest);
        try {
            specialty1 =  specialtyRepository.save(specialty1);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Error happend while saving in the database");
        }

        SpecialtyRequest specialtyRequest1 = specialtyMapper.toResponse(specialty1);
        return specialtyRequest1;
    }

    @Override
    public List<Specialty> getAllSpecialties() {
        return specialtyRepository.findAll();
    }
}
