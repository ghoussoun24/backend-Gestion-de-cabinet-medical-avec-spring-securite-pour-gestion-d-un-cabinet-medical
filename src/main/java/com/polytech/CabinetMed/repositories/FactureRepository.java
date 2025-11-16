package com.polytech.CabinetMed.repositories;

import com.polytech.CabinetMed.model.Facture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactureRepository extends JpaRepository<Facture, Long> {
}
