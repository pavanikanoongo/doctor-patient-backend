package com.DoctorPatientBackend.docpat.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
// Note: jakarta.validation.constraints.NotBlank was removed as it is for String types.

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Data Transfer Object (DTO) for Appointment, configured for JSON deserialization and validation.
 * This DTO is used to receive data from the client, handling custom date/time formats
 * and ensuring required fields are present.
 */
public class AppointmentDTO {

    private Long id;

    // Fixed: Using @NotNull for Long type IDs, as @NotBlank is only for Strings.
    @NotNull(message = "Doctor ID is required.")
    private Long doctorId;

    // Fixed: Using @NotNull for Long type IDs.
    @NotNull(message = "Patient ID is required.")
    private Long patientId;

    @NotNull(message = "Slot date is required.")
    // FIX 1: Set the date pattern to dd_MM_yyyy
    @JsonFormat(pattern = "dd_MM_yyyy")
    private LocalDate slotDate;

    @NotNull(message = "Slot time is required.")
    // FIX 2: Set the time pattern to 12-hour format with AM/PM indicator
    @JsonFormat(pattern = "hh:mm a", locale = "en_US")
    private LocalTime slotTime;

    @NotNull(message = "Amount is required.")
    private Integer amount;

    private Boolean isCompleted;
    private Boolean cancelled;
    private Boolean payment;

    // Default no-argument constructor (required by Jackson)
    public AppointmentDTO() {}

    /**
     * Constructor for converting data models (e.g., entity) to DTO.
     */
    public AppointmentDTO(Long id, Long doctorId, Long patientId, LocalDate slotDate, LocalTime slotTime,
                          Integer amount, Boolean isCompleted, Boolean cancelled, Boolean payment) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.slotDate = slotDate;
        this.slotTime = slotTime;
        this.amount = amount;
        this.isCompleted = isCompleted;
        this.cancelled = cancelled;
        this.payment = payment;
    }

    // --- Getters and Setters (Fixed naming to match fields) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Fixed: Renamed from getDocId/setDocId
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    // Fixed: Renamed from getPatId/setPatId
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public LocalDate getSlotDate() { return slotDate; }
    public void setSlotDate(LocalDate slotDate) { this.slotDate = slotDate; }

    public LocalTime getSlotTime() { return slotTime; }
    public void setSlotTime(LocalTime slotTime) { this.slotTime = slotTime; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public Boolean getIsCompleted() { return isCompleted; }
    public void setIsCompleted(Boolean isCompleted) { this.isCompleted = isCompleted; }

    public Boolean getCancelled() { return cancelled; }
    public void setCancelled(Boolean cancelled) { this.cancelled = cancelled; }

    public Boolean getPayment() { return payment; }
    public void setPayment(Boolean payment) { this.payment = payment; }
}
