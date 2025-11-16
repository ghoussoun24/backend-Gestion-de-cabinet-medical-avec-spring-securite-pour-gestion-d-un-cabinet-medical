package com.polytech.CabinetMed.controllers;

import com.polytech.CabinetMed.model.APCI;
import com.polytech.CabinetMed.repositories.APCIRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/apci")
@RequiredArgsConstructor
public class APCIController {

    private final APCIRepository apciRepository;

    @GetMapping
    public List<APCI> getAPCIs() {
        return apciRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<APCI> getAPCI(@PathVariable Long id) {
        return apciRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public APCI addAPCI(@RequestBody APCI apci) {
        return apciRepository.save(apci);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APCI> updateAPCI(@PathVariable Long id, @RequestBody APCI updatedAPCI) {
        return apciRepository.findById(id)
                .map(apci -> {
                    apci.setNomDocteur(updatedAPCI.getNomDocteur());
                    apci.setSpecialite(updatedAPCI.getSpecialite());
                    apci.setTeleCabinet(updatedAPCI.getTeleCabinet());
                    apci.setCodeAPCI(updatedAPCI.getCodeAPCI());
                    apci.setDate(updatedAPCI.getDate());
                    apci.setTauxCouverture(updatedAPCI.getTauxCouverture());
                    apci.setConsultation(updatedAPCI.getConsultation());
                    return ResponseEntity.ok(apciRepository.save(apci));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (apciRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        apciRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
