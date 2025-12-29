package com.DoctorPatientBackend.docpat.controller;

import com.DoctorPatientBackend.docpat.model.Patient;
import com.DoctorPatientBackend.docpat.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        Patient savedPatient = patientService.createPatient(patient);
        return new ResponseEntity<>(savedPatient, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.findAllPatients();
        return new ResponseEntity<>(patients, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patient = patientService.findPatientById(id);

        return patient.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patientDetails) {
        // Calls the service layer to perform the update logic
        Optional<Patient> updatedPatient = patientService.updatePatient(id, patientDetails);

        // Returns 200 OK with the updated object, or 404 Not Found if the ID doesn't exist
        return updatedPatient.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- NEW METHOD: Handles DELETE /api/patients/{id} for deleting a patient ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        // Calls the service layer to perform the delete logic
        boolean isDeleted = patientService.deletePatient(id);

        if (isDeleted) {
            // 204 No Content is the standard response for successful deletion
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // 404 Not Found if the patient ID does not exist
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
