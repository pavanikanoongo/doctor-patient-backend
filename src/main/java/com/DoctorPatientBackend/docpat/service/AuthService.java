package com.DoctorPatientBackend.docpat.service;

import com.DoctorPatientBackend.docpat.model.Doctor;
import com.DoctorPatientBackend.docpat.model.Patient;
import com.DoctorPatientBackend.docpat.repository.DoctorRepository;
import com.DoctorPatientBackend.docpat.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AuthService(DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    // Logic for Doctor Login
    public Optional<Doctor> loginDoctor(String email, String password) {
        Optional<Doctor> doctor = doctorRepository.findByEmail(email);

        // Simple password check (Note: Use hashed passwords in production!)
        if (doctor.isPresent() && doctor.get().getPassword().equals(password)) {
            return doctor;
        }
        return Optional.empty();
    }

    // Logic for Patient Login
    public Optional<Patient> loginPatient(String email, String password) {
        Optional<Patient> patient = patientRepository.findByEmail(email);

        // Simple password check (Note: Use hashed passwords in production!)
        if (patient.isPresent() && patient.get().getPassword().equals(password)) {
            return patient;
        }
        return Optional.empty();
    }
}
