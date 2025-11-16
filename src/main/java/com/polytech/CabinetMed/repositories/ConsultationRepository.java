package com.polytech.CabinetMed.repositories;

import com.polytech.CabinetMed.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
}
