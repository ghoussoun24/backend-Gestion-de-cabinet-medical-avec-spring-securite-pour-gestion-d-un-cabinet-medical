package com.polytech.CabinetMed.repositories;

import com.polytech.CabinetMed.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
