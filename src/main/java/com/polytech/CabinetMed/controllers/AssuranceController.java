package com.polytech.CabinetMed.controllers;


import com.polytech.CabinetMed.model.Assurance;
import com.polytech.CabinetMed.repositories.AssuranceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/assurances")
@RequiredArgsConstructor
public class AssuranceController {

    private final AssuranceRepository assuranceRepository;

    @GetMapping
    public List<Assurance> getAssurances() {
        return assuranceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assurance> getAssurance(@PathVariable Long id) {
        return assuranceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Assurance addAssurance(@RequestBody Assurance assurance) {
        return assuranceRepository.save(assurance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assurance> updateAssurance(@PathVariable Long id, @RequestBody Assurance updatedAssurance) {
        return assuranceRepository.findById(id)
                .map(assurance -> {
                    assurance.setType(updatedAssurance.getType());
                    assurance.setDateValidite(updatedAssurance.getDateValidite());
                    assurance.setPatient(updatedAssurance.getPatient());
                    return ResponseEntity.ok(assuranceRepository.save(assurance));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (assuranceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        assuranceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
