package com.DoctorPatientBackend.docpat.controller;

import com.DoctorPatientBackend.docpat.model.Doctor;
import com.DoctorPatientBackend.docpat.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.createDoctor(doctor);
        return new ResponseEntity<>(savedDoctor, HttpStatus.CREATED);
    }

    @GetMapping("/specialties")
    public List<String> getAllDistinctSpecialties() {
        return doctorService.findAllDistinctSpecialties();
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getDoctors(
            @RequestParam(required = false) Optional<String> name,
            @RequestParam(required = false) Optional<String> specialty) {

        List<Doctor> doctors;

        if (name.isPresent() && !name.get().isBlank()) {
            doctors = doctorService.findByNameContaining(name.get());

            // 2. Check for Specialty filter
        } else if (specialty.isPresent() && !specialty.get().isBlank()) {
            doctors = doctorService.findDoctorsBySpecialty(specialty.get());

            // 3. Default: return all
        } else {
            doctors = doctorService.findAllDoctors();
        }

        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.findDoctorById(id);

        return doctor.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctorDetails) {
        // We assume the doctorService.updateDoctor method returns an Optional containing
        // the updated Doctor if successful, or an empty Optional if the ID is not found.
        Optional<Doctor> updatedDoctor = doctorService.updateDoctor(id, doctorDetails);

        return updatedDoctor.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // New DELETE Request (Delete Doctor by ID)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        // We assume the doctorService.deleteDoctor method returns a boolean:
        // true if the doctor was found and deleted, false otherwise.
        boolean isDeleted = doctorService.deleteDoctor(id);

        if (isDeleted) {
            // 204 No Content is the standard response for successful deletion
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // 404 Not Found if the doctor ID does not exist
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
