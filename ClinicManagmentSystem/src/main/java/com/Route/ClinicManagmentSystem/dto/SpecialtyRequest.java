package com.Route.ClinicManagmentSystem.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SpecialtyRequest(


        @NotNull @NotBlank String name  , @NotNull @NotBlank String description) {
}
