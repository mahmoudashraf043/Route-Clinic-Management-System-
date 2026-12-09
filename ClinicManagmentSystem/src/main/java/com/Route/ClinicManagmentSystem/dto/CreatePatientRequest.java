package com.Route.ClinicManagmentSystem.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class CreatePatientRequest {


    @NotBlank
    @NotNull
    String name;

    @Email@NotBlank
    String email;

    String address;

    @NotNull@NotBlank@Length(min = 10)
    String password;

    @NotNull@NotBlank
    LocalDate dateOfBirth;

    @NotNull@NotBlank
    String phoneNumber;

    @NotNull@NotBlank
    String gender;

}
