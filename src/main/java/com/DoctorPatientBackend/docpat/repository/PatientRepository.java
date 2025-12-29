package com.DoctorPatientBackend.docpat.repository;

import com.DoctorPatientBackend.docpat.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    // Custom method to support login: find a patient by their email address
    Optional<Patient> findByEmail(String email);
    // Custom method to find a patient by the front-end patientId
    Optional<Patient> findById(Long patientId);
}
