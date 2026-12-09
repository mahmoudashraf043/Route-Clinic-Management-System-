package com.Route.ClinicManagmentSystem.dto;

public record CreateDoctorResponse(

        String name,
        String description,
        String email,
        String licensesNumber,
        String ConsultationFee,
        String specialtyName,
        Long specialtyId


) {
}
