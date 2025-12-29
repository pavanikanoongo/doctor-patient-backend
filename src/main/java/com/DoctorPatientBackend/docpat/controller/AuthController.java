package com.DoctorPatientBackend.docpat.controller;

import com.DoctorPatientBackend.docpat.dto.LoginRequest;
import com.DoctorPatientBackend.docpat.model.Doctor;
import com.DoctorPatientBackend.docpat.model.Patient;
import com.DoctorPatientBackend.docpat.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin // Essential for allowing your frontend to make requests
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Endpoint for Doctor Login: POST /api/auth/doctor/login
    @PostMapping("/doctor/login")
    public ResponseEntity<?> loginDoctor(@RequestBody LoginRequest request) {
        Optional<Doctor> doctor = authService.loginDoctor(request.getEmail(), request.getPassword());

        if (doctor.isPresent()) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "token", doctor.get().getId(), // Returns the doctor's front-end ID as a mock token
                    "message", "Welcome, " + doctor.get().getName() + "!"
            ));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "success", false,
                    "message", "Invalid email or password."
            ));
        }
    }

    // Endpoint for Patient Login: POST /api/auth/patient/login
    @PostMapping("/patient/login")
    public ResponseEntity<?> loginPatient(@RequestBody LoginRequest request) {
        Optional<Patient> patient = authService.loginPatient(request.getEmail(), request.getPassword());

        if (patient.isPresent()) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "token", patient.get().getId(), // Returns the patient's front-end ID as a mock token
                    "message", "Welcome back, " + patient.get().getName() + "!"
            ));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "success", false,
                    "message", "Invalid patient email or password."
            ));
        }
    }
}
