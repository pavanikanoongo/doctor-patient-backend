package com.DoctorPatientBackend.docpat.controller;

import com.DoctorPatientBackend.docpat.dto.SpecialityDto;
import com.DoctorPatientBackend.docpat.service.SpecialityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * The Controller layer handles incoming HTTP requests.
 * It uses the SpecialityService to perform business operations and
 * returns the results as HTTP responses.
 */
@RestController
@RequestMapping("/api/specialities")
public class SpecialityController {

    private final SpecialityService specialityService;

    // Dependency Injection for the Service layer
    public SpecialityController(SpecialityService specialityService) {
        this.specialityService = specialityService;
    }

    /**
     * Handles HTTP GET request to fetch all specialities.
     * Endpoint: GET /api/v1/specialities
     * @return ResponseEntity containing a list of SpecialityDto records.
     */
    @GetMapping
    public ResponseEntity<List<SpecialityDto>> getAllSpecialities() {
        // Delegate business logic to the service layer and return a 200 OK response
        List<SpecialityDto> specialities = specialityService.getAllSpecialities();
        return ResponseEntity.ok(specialities);
    }
}
