package com.DoctorPatientBackend.docpat.repository;

import com.DoctorPatientBackend.docpat.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Doctor entities, combining standard CRUD operations,
 * custom lookups by email/ID, and a query for distinct specialities.
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    /**
     * Finds a Doctor by their email address, typically used for login or unique constraint checking.
     * @param email The doctor's email address.
     * @return An Optional containing the Doctor if found, or empty otherwise.
     */
    Optional<Doctor> findByEmail(String email);

    /**
     * Finds a Doctor by their ID.
     * @param id The doctor's ID.
     * @return An Optional containing the Doctor if found, or empty otherwise.
     */
    Optional<Doctor> findById(Long id);

    List<Doctor> findBySpecialty(String specialty);
    /**
     * Custom JPQL query to select all distinct values from the 'specialty' column
     * in the Doctor table. This supports the feature to list all available specialities.
     * @return A list of unique specialty strings, ordered alphabetically.
     */
    @Query("SELECT DISTINCT d.specialty FROM Doctor d ORDER BY d.specialty ASC")
    List<String> findDistinctSpecialties();

    List<Doctor> findByNameContainingIgnoreCase(String name);
    List<Doctor> findBySpecialtyIgnoreCase(String specialty);

}
