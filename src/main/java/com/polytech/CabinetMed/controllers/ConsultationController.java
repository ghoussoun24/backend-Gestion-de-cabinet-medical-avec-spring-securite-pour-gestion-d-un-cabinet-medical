package com.polytech.CabinetMed.controllers;


import com.polytech.CabinetMed.model.Consultation;
import com.polytech.CabinetMed.repositories.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationRepository consultationRepository;

    @GetMapping
    public List<Consultation> getConsultations() {
        return consultationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consultation> getConsultation(@PathVariable Long id) {
        return consultationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Consultation addConsultation(@RequestBody Consultation consultation) {
        return consultationRepository.save(consultation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Consultation> updateConsultation(@PathVariable Long id, @RequestBody Consultation updatedConsultation) {
        return consultationRepository.findById(id)
                .map(consultation -> {
                    consultation.setDate(updatedConsultation.getDate());
                    consultation.setDiagnostic(updatedConsultation.getDiagnostic());
                    consultation.setPatient(updatedConsultation.getPatient());
                    consultation.setOrdonnances(updatedConsultation.getOrdonnances());
                    consultation.setApci(updatedConsultation.getApci());
                    return ResponseEntity.ok(consultationRepository.save(consultation));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!consultationRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        consultationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
