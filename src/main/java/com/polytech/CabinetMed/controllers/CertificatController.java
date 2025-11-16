package com.polytech.CabinetMed.controllers;


import com.polytech.CabinetMed.model.Certificat;
import com.polytech.CabinetMed.repositories.CertificatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/certificats")
@RequiredArgsConstructor
public class CertificatController {

    private final CertificatRepository certificatRepository;

    @GetMapping
    public List<Certificat> getCertificats() {
        return certificatRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Certificat> getCertificat(@PathVariable Long id) {
        return certificatRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Certificat addCertificat(@RequestBody Certificat certificat) {
        return certificatRepository.save(certificat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Certificat> updateCertificat(@PathVariable Long id, @RequestBody Certificat updatedCertificat) {
        return certificatRepository.findById(id)
                .map(certificat -> {
                    certificat.setDate(updatedCertificat.getDate());
                    certificat.setNombreJours(updatedCertificat.getNombreJours());
                    certificat.setDescription(updatedCertificat.getDescription());
                    certificat.setPatient(updatedCertificat.getPatient());
                    return ResponseEntity.ok(certificatRepository.save(certificat));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!certificatRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        certificatRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
