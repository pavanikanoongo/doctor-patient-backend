package com.DoctorPatientBackend.docpat.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Maps to 'id' (character varying, NOT NULL)

    @Column(name = "doctor_id", nullable = false)
    private Long docId; // Maps to 'doctor_id' (character varying, NOT NULL)

    @Column(name = "patient_id", nullable = false)
    private Long patId; // Maps to 'patient_id' (character varying, NOT NULL)

    @JsonFormat(pattern = "MM_dd_yyyy")
    @Column(name = "slot_date", nullable = false)
    private LocalDate slotDate; // Maps to 'slot_date' (date, NOT NULL)

    @JsonFormat(pattern = "HH:mm:ss")
    @Column(name = "slot_time", nullable = false)
    private LocalTime slotTime; // Maps to 'slot_time' (time without time zone, NOT NULL)

    @Column(name = "amount")
    private Integer amount; // Maps to 'amount' (integer, Nullable)

    @Column(name = "is_completed")
    private Boolean isCompleted = false; // Maps to 'is_completed' (boolean, default false)

    @Column(name = "cancelled")
    private Boolean cancelled = false; // Maps to 'cancelled' (boolean, default false)

    @Column(name = "payment")
    private Boolean payment = false; // Maps to 'payment' (boolean, default false)

    // Default constructor required by JPA
    public Appointment() {}

    // Constructor for data initialization (excluding ID)
    public Appointment(Long docId, Long patId, LocalDate slotDate, LocalTime slotTime, Integer amount, Boolean isCompleted, Boolean cancelled, Boolean payment) {
        this.docId = docId;
        this.patId = patId;
        this.slotDate = slotDate;
        this.slotTime = slotTime;
        this.amount = amount;
        this.isCompleted = isCompleted;
        this.cancelled = cancelled;
        this.payment = payment;
    }

    // --- Getters and Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDocId() { return docId; }
    public void setDocId(Long docId) { this.docId = docId; }

    public Long getPatId() { return patId; }
    public void setPatId(Long patId) { this.patId = patId; }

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
