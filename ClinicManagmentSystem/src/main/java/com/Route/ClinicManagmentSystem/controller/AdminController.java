package com.Route.ClinicManagmentSystem.controller;

import com.Route.ClinicManagmentSystem.model.Doctor;
import com.Route.ClinicManagmentSystem.model.Specialty;
import com.Route.ClinicManagmentSystem.service.AdminService;
import com.Route.ClinicManagmentSystem.service.DoctorService;
import com.Route.ClinicManagmentSystem.service.SpecialtyService;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@Data
public class AdminController {

    private final AdminService adminService;
    private final SpecialtyService specialtyService;
    private final DoctorService doctorService;

    public AdminController(AdminService adminService ,  SpecialtyService specialtyService ,  DoctorService doctorService) {
        this.adminService = adminService;
        this.specialtyService = specialtyService;
        this.doctorService = doctorService;
    }


    @PostMapping("/createSpecialy")
    public Specialty createSpecialy(@RequestBody Specialty specialty){
            return specialtyService.createSpecialty(specialty);
    }

    @PostMapping("/createDoctor")
    public Doctor createDoctor(@RequestBody Doctor doctor){
        return doctorService.createDoctor(doctor);
    }






}
