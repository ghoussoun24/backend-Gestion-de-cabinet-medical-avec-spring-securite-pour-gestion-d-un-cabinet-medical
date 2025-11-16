package com.polytech.CabinetMed.controllers;


import com.polytech.CabinetMed.model.Ordonnance;
import com.polytech.CabinetMed.repositories.OrdonnanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/ordonnances")
@RequiredArgsConstructor
public class OrdonnanceController {

    private final OrdonnanceRepository ordonnanceRepository;

    @GetMapping
    public List<Ordonnance> getOrdonnances() {
        return ordonnanceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ordonnance> getOrdonnance(@PathVariable Long id) {
        return ordonnanceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Ordonnance addOrdonnance(@RequestBody Ordonnance ordonnance) {
        return ordonnanceRepository.save(ordonnance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ordonnance> updateOrdonnance(@PathVariable Long id, @RequestBody Ordonnance updatedOrdonnance) {
        return ordonnanceRepository.findById(id)
                .map(ordonnance -> {
                    ordonnance.setDate(updatedOrdonnance.getDate());
                    ordonnance.setNomMedicament(updatedOrdonnance.getNomMedicament());
                    ordonnance.setFormMedicament(updatedOrdonnance.getFormMedicament());
                    ordonnance.setConsultation(updatedOrdonnance.getConsultation());
                    return ResponseEntity.ok(ordonnanceRepository.save(ordonnance));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (ordonnanceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        ordonnanceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
