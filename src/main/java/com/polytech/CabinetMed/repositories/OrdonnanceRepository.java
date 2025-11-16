package com.polytech.CabinetMed.repositories;

import com.polytech.CabinetMed.model.Ordonnance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdonnanceRepository extends JpaRepository <Ordonnance, Long> {
}
