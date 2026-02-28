package org.pm.stack.patientservice.repository;

import org.pm.stack.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    boolean existsByEmail(String email);
    //ignore Email while searching
    boolean existsByEmailAndIdNot(String email, UUID id);
}
