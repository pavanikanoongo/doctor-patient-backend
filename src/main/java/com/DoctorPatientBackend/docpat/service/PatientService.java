package com.DoctorPatientBackend.docpat.service;

import com.DoctorPatientBackend.docpat.model.Patient;
import com.DoctorPatientBackend.docpat.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient createPatient(Patient patient) {
        patient.setId(null);
        return patientRepository.save(patient);
    }

    public List<Patient> findAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> findPatientById(Long id) {
        return patientRepository.findById(id);
    }

    public Optional<Patient> updatePatient(Long id, Patient patientDetails) {
        Optional<Patient> existingPatient = patientRepository.findById(id);

        if (existingPatient.isPresent()) {
            Patient patientToUpdate = existingPatient.get();

            // Add null checks for all fields to support partial updates (PATCH behavior)
            if (patientDetails.getName() != null) {
                patientToUpdate.setName(patientDetails.getName());
            }

            // NOTE: Email and Password updates are usually handled on dedicated, secure forms.
            // It's generally safer to exclude them from a general profile update endpoint.
            if (patientDetails.getEmail() != null) {
                patientToUpdate.setEmail(patientDetails.getEmail());
            }
            if (patientDetails.getPassword() != null) {
                patientToUpdate.setPassword(patientDetails.getPassword());
            }

            if (patientDetails.getPhone() != null) {
                patientToUpdate.setPhone(patientDetails.getPhone());
            }
            if (patientDetails.getImageUrl() != null) {
                patientToUpdate.setImageUrl(patientDetails.getImageUrl());
            }
            if (patientDetails.getGender() != null) {
                patientToUpdate.setGender(patientDetails.getGender());
            }
            if (patientDetails.getDob() != null) {
                patientToUpdate.setDob(patientDetails.getDob());
            }

            if (patientDetails.getAddressLine1() != null) {
                patientToUpdate.setAddressLine1(patientDetails.getAddressLine1());
            }
            if (patientDetails.getAddressLine2() != null) {
                patientToUpdate.setAddressLine2(patientDetails.getAddressLine2());
            }

            Patient updatedPatient = patientRepository.save(patientToUpdate);
            return Optional.of(updatedPatient);
        } else {
            return Optional.empty();
        }
    }

    public boolean deletePatient(Long id) {
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
