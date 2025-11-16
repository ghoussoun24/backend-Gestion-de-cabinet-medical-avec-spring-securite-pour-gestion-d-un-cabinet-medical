package com.polytech.CabinetMed.controllers;


import com.polytech.CabinetMed.model.Facture;
import com.polytech.CabinetMed.repositories.FactureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/factures")
@RequiredArgsConstructor
public class FactureController {

    private final FactureRepository factureRepository;

    @GetMapping
    public List<Facture> getFactures() {
        return factureRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Facture> getFacture(@PathVariable Long id) {
        return factureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Facture addFacture(@RequestBody Facture facture) {
        return factureRepository.save(facture);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Facture> updateFacture(@PathVariable Long id, @RequestBody Facture updatedFacture) {
        return factureRepository.findById(id)
                .map(facture -> {
                    facture.setDate(updatedFacture.getDate());
                    facture.setMontant(updatedFacture.getMontant());
                    facture.setStatus(updatedFacture.getStatus());
                    facture.setConsultation(updatedFacture.getConsultation());
                    return ResponseEntity.ok(factureRepository.save(facture));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!factureRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        factureRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
