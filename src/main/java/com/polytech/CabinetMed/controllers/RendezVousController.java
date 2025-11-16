package com.polytech.CabinetMed.controllers;



import com.polytech.CabinetMed.model.RendezVous;
import com.polytech.CabinetMed.repositories.RendezVousRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/rendezvous")
@RequiredArgsConstructor
public class RendezVousController {

    private final RendezVousRepository rendezVousRepository;

    @GetMapping
    public List<RendezVous> getRendezVous() {
        return rendezVousRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RendezVous> getRendezVousById(@PathVariable Long id) {
        return rendezVousRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RendezVous addRendezVous(@RequestBody RendezVous rdv) {
        return rendezVousRepository.save(rdv);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RendezVous> updateRendezVous(@PathVariable Long id, @RequestBody RendezVous updatedRdv) {
        return rendezVousRepository.findById(id)
                .map(rdv -> {
                    rdv.setDate(updatedRdv.getDate());
                    rdv.setStatuts(updatedRdv.getStatuts());
                    rdv.setPatient(updatedRdv.getPatient());
                    return ResponseEntity.ok(rendezVousRepository.save(rdv));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!rendezVousRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        rendezVousRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
