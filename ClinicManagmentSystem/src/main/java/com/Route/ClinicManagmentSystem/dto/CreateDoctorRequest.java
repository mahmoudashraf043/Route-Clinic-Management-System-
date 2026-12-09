package com.Route.ClinicManagmentSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record CreateDoctorRequest(

        @NotBlank(message = "name must not be null or empty")
        @NotNull
        String name,
        @NotBlank
        @Email
        String email,
        @Length(min = 10)
        String password,
        @NotBlank
        @NotNull
        String licensesNumber,
        @NotBlank
        @NotNull
        String ConsultationFee,
        String description,
        @NotNull
        Long specialtyId

) {
}
