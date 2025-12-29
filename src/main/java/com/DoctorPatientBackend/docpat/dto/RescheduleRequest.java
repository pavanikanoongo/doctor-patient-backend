package com.DoctorPatientBackend.docpat.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for rescheduling an appointment.
 * This version enforces robust date and time parsing by setting
 * explicit patterns and the 'en_US' locale for AM/PM indicators.
 */
public class RescheduleRequest {

    @NotNull(message = "New slot date is required.")
    // Format must match the client input string, e.g., "05_11_2024"
    @JsonFormat(pattern = "dd_MM_yyyy")
    private LocalDate slotDate;

    @NotNull(message = "New slot time is required.")
    // FIX: Using 'hh:mm a' pattern for 12-hour time with AM/PM.
    // CRITICAL: Setting locale to en_US ensures the 'AM' and 'PM' indicators
    // are correctly recognized, regardless of the server's default locale.
    @JsonFormat(pattern = "hh:mm a", locale = "en_US")
    private LocalTime slotTime;

    // --- Getters and Setters (Required for Jackson Deserialization) ---
    // These are used implicitly by Spring/Jackson to populate the object.

    public LocalDate getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(LocalDate slotDate) {
        this.slotDate = slotDate;
    }

    public LocalTime getSlotTime() {
        return slotTime;
    }

    public void setSlotTime(LocalTime slotTime) {
        this.slotTime = slotTime;
    }
}
