package com.Route.ClinicManagmentSystem.serviceImpl;

import com.Route.ClinicManagmentSystem.model.Specialty;
import com.Route.ClinicManagmentSystem.repository.SpecialtyRepository;
import com.Route.ClinicManagmentSystem.service.SpecialtyService;
import org.springframework.stereotype.Service;

@Service
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository specialtyRepository;

    public SpecialtyServiceImpl(SpecialtyRepository specialtyRepository) {
        this.specialtyRepository = specialtyRepository;
    }

    @Override
    public Specialty createSpecialty(Specialty specialty) {

        if(specialty.getName() == null || specialty.getDescription() == null){
            throw new RuntimeException();
        }

        if(specialtyRepository.existsSpecialtyByName( specialty.getName())){
            throw new RuntimeException("Specialty with name " + specialty.getName() + " already exists");
        }
        Specialty specialty1 = new   Specialty();
        try {
            specialty1 =  specialtyRepository.save(specialty);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Error happend while saving in the database");
        }
        return specialty1;
    }
}
