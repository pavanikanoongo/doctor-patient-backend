package com.DoctorPatientBackend.docpat.service;

import com.DoctorPatientBackend.docpat.dto.SpecialityDto;
import com.DoctorPatientBackend.docpat.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Service implementation to retrieve specialities directly from the Doctor data.
 * This class injects the DoctorRepository to query for distinct specialty names
 * and maps the results to SpecialityDto objects, assigning a sequential ID
 * for frontend use.
 */
@Service
public class SpecialityService {

    private final DoctorRepository doctorRepository;

    public SpecialityService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    /**
     * Retrieves a list of unique specialty names available in the Doctor records
     * by querying the distinct values from the Doctor table.
     * Maps the resulting strings to SpecialityDto records, using the list index (starting at 1) as a pseudo-ID.
     * @return A List of SpecialityDto objects.
     */
    public List<SpecialityDto> getAllSpecialities() {
        // 1. Get List<String> of distinct specialities from the repository
        List<String> rawSpecialities = doctorRepository.findDistinctSpecialties();

        // 2. Map the raw strings to SpecialityDto, using the list index (starting at 1) as the ID.
        return IntStream.range(0, rawSpecialities.size())
                // The index 'i' starts at 0, so we use 'i + 1' for the 1-based Long ID.
                .mapToObj(i -> new SpecialityDto((long) i + 1, rawSpecialities.get(i)))
                .collect(Collectors.toList());
    }
}
