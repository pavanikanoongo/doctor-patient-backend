package com.DoctorPatientBackend.docpat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * A record representing the data contract for a Speciality returned via the API.
 * This DTO now includes an ID for frontend tracking, even though specialities are
 * currently derived from Doctor entities.
 */
public record SpecialityDto(
        @NotNull
        Long id,
        @NotBlank(message = "Speciality name cannot be empty")
        String speciality
) {
    // The record automatically provides the constructor, getters, equals(), and hashCode()
}
