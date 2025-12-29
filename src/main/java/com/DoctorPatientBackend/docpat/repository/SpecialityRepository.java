package com.DoctorPatientBackend.docpat.repository;

import com.DoctorPatientBackend.docpat.model.Speciality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Speciality entities.
 * Spring Data JPA automatically provides basic CRUD (Create, Read, Update, Delete)
 * operations for the Speciality model, using Long as the primary key type.
 * * This is the bridge between the service layer (SpecialityService) and the database.
 */
@Repository
public interface SpecialityRepository extends JpaRepository<Speciality, Long> {
    // The JpaRepository interface already includes the findAll() method used in the service.
    // No custom methods are needed here yet.
}
