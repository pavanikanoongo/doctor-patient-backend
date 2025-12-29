package com.DoctorPatientBackend.docpat.repository;

import com.DoctorPatientBackend.docpat.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatId(Long patId);

    List<Appointment> findByDocId(Long docId);

    boolean existsByDocIdAndSlotDateAndSlotTime(Long docId, LocalDate slotDate, LocalTime slotTime);
}
