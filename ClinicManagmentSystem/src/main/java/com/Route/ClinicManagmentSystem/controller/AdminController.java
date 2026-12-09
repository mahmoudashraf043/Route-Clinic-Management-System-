package com.Route.ClinicManagmentSystem.controller;

import com.Route.ClinicManagmentSystem.dto.CreateDoctorRequest;
import com.Route.ClinicManagmentSystem.dto.CreateDoctorResponse;
import com.Route.ClinicManagmentSystem.dto.SpecialtyRequest;
import com.Route.ClinicManagmentSystem.model.Doctor;
import com.Route.ClinicManagmentSystem.model.Specialty;
import com.Route.ClinicManagmentSystem.service.AdminService;
import com.Route.ClinicManagmentSystem.service.DoctorService;
import com.Route.ClinicManagmentSystem.service.SpecialtyService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Data
public class AdminController {

    private final AdminService adminService ;
    private final SpecialtyService specialtyService;
    private final DoctorService doctorService;

    public AdminController(AdminService adminService ,  SpecialtyService specialtyService ,  DoctorService doctorService) {
        this.adminService = adminService;
        this.specialtyService = specialtyService;
        this.doctorService = doctorService;
    }


    @PostMapping("/createSpecialy")
    public SpecialtyRequest createSpecialy(@Valid @RequestBody SpecialtyRequest specialtyRequest){
            return specialtyService.createSpecialty(specialtyRequest);
    }

    @PostMapping("/createDoctor")
    public CreateDoctorResponse createDoctor(@Valid @RequestBody CreateDoctorRequest doctorRequest){
        return doctorService.createDoctor(doctorRequest);
    }

    @GetMapping("/getAllSpecialties")
    public List<Specialty> getAllSpecialties(){
        return specialtyService.getAllSpecialties();
    }







}
