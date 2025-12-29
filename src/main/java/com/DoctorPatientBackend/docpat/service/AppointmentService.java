package com.DoctorPatientBackend.docpat.service;

import com.DoctorPatientBackend.docpat.model.Appointment;
import com.DoctorPatientBackend.docpat.repository.AppointmentRepository;
import com.DoctorPatientBackend.docpat.dto.AppointmentDTO;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AppointmentService {

    // -----------------------------------------------------------------
    // CUSTOM EXCEPTION CLASSES
    // -----------------------------------------------------------------

    /** Thrown when a resource cannot be found by its ID. */
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }

    /** Thrown when a creation or update attempt violates business rules (e.g., slot already booked). */
    @ResponseStatus(HttpStatus.CONFLICT)
    public static class ConflictException extends RuntimeException {
        public ConflictException(String message) {
            super(message);
        }
    }

    // -----------------------------------------------------------------

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // --- GET/READ Methods ---

    /**
     * Retrieves all appointments in the system.
     */
    public List<Appointment> findAllAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        // Assuming Appointment entity and Repository use 'patId'
        return appointmentRepository.findByPatId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        // Assuming Appointment entity and Repository use 'docId'
        return appointmentRepository.findByDocId(doctorId);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
    }

    // --- POST/CREATE Method ---

    @Transactional
    public Appointment createAppointment(AppointmentDTO dto) {
        // 1. Availability Check (Business Logic)
        // FIX: Replaced old dto.getDocId() with new dto.getDoctorId()
        if (appointmentRepository.existsByDocIdAndSlotDateAndSlotTime(dto.getDoctorId(), dto.getSlotDate(), dto.getSlotTime())) {
            // FIX: Replaced old dto.getDocId() with new dto.getDoctorId() in the message
            throw new ConflictException("The slot on " + dto.getSlotDate() + " at " + dto.getSlotTime() + " is already booked for Doctor " + dto.getDoctorId());
        }

        // 2. Convert DTO to Entity
        Appointment appointment = new Appointment();
        // CRITICAL FIX: Removed manual ID assignment: appointment.setId(Long.valueOf(UUID.randomUUID().toString()));
        // The ID should be left null for the database to auto-generate (e.g., using @GeneratedValue)

        // Mapping DTO data to Entity fields (assuming the entity uses setDocId/setPatId)
        appointment.setDocId(dto.getDoctorId());
        appointment.setPatId(dto.getPatientId());
        appointment.setSlotDate(dto.getSlotDate());
        appointment.setSlotTime(dto.getSlotTime());
        appointment.setAmount(dto.getAmount());

        // Set initial status defaults
        appointment.setIsCompleted(false);
        appointment.setCancelled(false);
        appointment.setPayment(dto.getPayment() != null ? dto.getPayment() : false); // Use DTO value if present, otherwise default to false

        // 3. Save and return
        return appointmentRepository.save(appointment);
    }

    // --- PUT/UPDATE Methods ---

    @Transactional
    public Appointment completeAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));

        appointment.setIsCompleted(true);
        appointment.setCancelled(false);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + appointmentId));

        appointment.setCancelled(true);
        appointment.setIsCompleted(false);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment rescheduleAppointment(
            Long appointmentId,
            LocalDate newSlotDate,
            LocalTime newSlotTime) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + appointmentId));

        // 1. Check for conflict in the NEW slot
        if (appointmentRepository.existsByDocIdAndSlotDateAndSlotTime(appointment.getDocId(), newSlotDate, newSlotTime)) {
            // Ensure we don't conflict with the appointment being rescheduled itself (only check if the slot is actually changing)
            if (!appointment.getSlotDate().equals(newSlotDate) || !appointment.getSlotTime().equals(newSlotTime)) {
                throw new ConflictException("The new slot on " + newSlotDate + " at " + newSlotTime + " is already booked for Doctor " + appointment.getDocId());
            }
        }

        // 2. Update and save
        appointment.setSlotDate(newSlotDate);
        appointment.setSlotTime(newSlotTime);
        appointment.setIsCompleted(false);
        appointment.setCancelled(false);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment updatePaymentStatus(Long appointmentId, boolean isPaid) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + appointmentId));

        appointment.setPayment(isPaid);

        return appointmentRepository.save(appointment);
    }
}
