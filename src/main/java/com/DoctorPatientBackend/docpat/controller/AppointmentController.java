package com.DoctorPatientBackend.docpat.controller;

import com.DoctorPatientBackend.docpat.dto.AppointmentDTO;
// Importing the external DTO
import com.DoctorPatientBackend.docpat.dto.RescheduleRequest;
import com.DoctorPatientBackend.docpat.model.Appointment;
import com.DoctorPatientBackend.docpat.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * REST Controller for managing Appointment resources.
 * It exposes the business logic defined in the AppointmentService.
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // --- GET Endpoints ---

    /**
     * Retrieves all appointments in the system.
     * Maps to: GET /api/appointments
     */
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        // Correctly calling findAllAppointments()
        List<Appointment> appointments = appointmentService.findAllAppointments();
        return ResponseEntity.ok(appointments);
    }

    /**
     * Retrieves a specific appointment by its ID.
     * Maps to: GET /api/appointments/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(appointment);
    }

    /**
     * Retrieves all appointments for a given patient ID.
     * Maps to: GET /api/appointments/patient/{patientId}
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatientId(@PathVariable Long patientId) {
        List<Appointment> appointments = appointmentService.getAppointmentsByPatientId(patientId);
        return ResponseEntity.ok(appointments);
    }

    /**
     * Retrieves all appointments for a given doctor ID.
     * Maps to: GET /api/appointments/doctor/{doctorId}
     */
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctorId(@PathVariable Long doctorId) {
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);
        return ResponseEntity.ok(appointments);
    }


    // --- POST Endpoint (Creation) ---

    /**
     * Books a new appointment.
     * Maps to: POST /api/appointments
     */
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@Valid @RequestBody AppointmentDTO dto) {
        Appointment createdAppointment = appointmentService.createAppointment(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAppointment);
    }

    // --- PUT/PATCH Endpoints (Updates) ---

    /**
     * Marks an appointment as completed.
     * Maps to: PATCH /api/appointments/{id}/complete
     */
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Appointment> completeAppointment(@PathVariable Long id) {
        Appointment updatedAppointment = appointmentService.completeAppointment(id);
        return ResponseEntity.ok(updatedAppointment);
    }

    /**
     * Cancels an appointment.
     * Maps to: PATCH /api/appointments/{id}/cancel
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Appointment> cancelAppointment(@PathVariable Long id) {
        Appointment updatedAppointment = appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(updatedAppointment);
    }

    /**
     * Updates the payment status of an appointment.
     * Maps to: PATCH /api/appointments/{id}/payment
     * Request body: {"isPaid": true/false}
     */
    @PatchMapping("/{id}/payment")
    public ResponseEntity<Appointment> updatePaymentStatus(@PathVariable Long id, @RequestBody PaymentStatusUpdate request) {
        Appointment updatedAppointment = appointmentService.updatePaymentStatus(id, request.isPaid());
        return ResponseEntity.ok(updatedAppointment);
    }

    /**
     * Reschedules an appointment to a new date and time.
     * Maps to: PATCH /api/appointments/{id}/reschedule
     * Request body: {"slotDate": "2025-01-01", "slotTime": "10:00:00"}
     */
    @PatchMapping("/{id}/reschedule")
    public ResponseEntity<Appointment> rescheduleAppointment(@PathVariable Long id, @RequestBody RescheduleRequest request) {
        Appointment updatedAppointment = appointmentService.rescheduleAppointment(
                id,
                // FIX: Use the correct getters for the external DTO
                request.getSlotDate(),
                request.getSlotTime()
        );
        return ResponseEntity.ok(updatedAppointment);
    }

    // --- Helper DTOs for PATCH Requests ---

    /** Simple internal DTO for payment status update request. */
    private static class PaymentStatusUpdate {
        private boolean isPaid;
        public boolean isPaid() { return isPaid; }
        public void setPaid(boolean paid) { isPaid = paid; }
    }

}
