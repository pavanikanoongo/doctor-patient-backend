package com.DoctorPatientBackend.docpat.service;

import com.DoctorPatientBackend.docpat.model.Doctor;
import com.DoctorPatientBackend.docpat.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor createDoctor(Doctor doctor) {
        // This part is now obsolete and causes errors
        doctor.setId(null);
        return doctorRepository.save(doctor);
    }

    public List<Doctor> findAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> findDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public List<Doctor> findDoctorsBySpecialty(String specialty) {
        // Assumes DoctorRepository has the findBySpeciality method defined
        return doctorRepository.findBySpecialty(specialty);
    }

    public List<String> findAllDistinctSpecialties() {
        // Assuming DoctorRepository has the method: @Query("SELECT DISTINCT d.speciality FROM Doctor d") List<String> findDistinctSpecialties();
        return doctorRepository.findDistinctSpecialties();
    }

    public Optional<Doctor> updateDoctor(Long id, Doctor doctorDetails) {
        Optional<Doctor> existingDoctorOptional = doctorRepository.findById(id);

        if (existingDoctorOptional.isPresent()) {
            Doctor existingDoctor = existingDoctorOptional.get();
            doctorDetails.setId(existingDoctor.getId());

            Doctor updatedDoctor = doctorRepository.save(doctorDetails);
            return Optional.of(updatedDoctor);
        } else {
            return Optional.empty();
        }
    }

    public boolean deleteDoctor(Long id) {
        if (doctorRepository.existsById(id)) {
            doctorRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public List<Doctor> findByNameContaining(String name) {
        // Assuming you have a DoctorRepository dependency
        return doctorRepository.findByNameContainingIgnoreCase(name);
    }

    // ... existing findAll() and findBySpecialty() methods
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    public List<Doctor> findBySpecialty(String specialty) {
        return doctorRepository.findBySpecialtyIgnoreCase(specialty);
    }
}
