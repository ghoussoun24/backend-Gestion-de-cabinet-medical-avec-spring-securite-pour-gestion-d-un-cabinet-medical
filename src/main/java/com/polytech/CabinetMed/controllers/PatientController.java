package com.polytech.CabinetMed.controllers;



import com.polytech.CabinetMed.model.Patient;
import com.polytech.CabinetMed.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientRepository patientRepository;
    @PreAuthorize("hasAuthority('DOCTOR')")
    @GetMapping
    public List<Patient> getPatients() {
        return patientRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        return patientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PreAuthorize("hasAuthority('DOCTOR')")
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {
       Patient newPatient = patientRepository.save(patient);
        return ResponseEntity.status(201).body(newPatient);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient updatedPatient) {
        return patientRepository.findById(id)
                .map(patient -> {
                    patient.setNom(updatedPatient.getNom());
                    patient.setPrenom(updatedPatient.getPrenom());
                    patient.setDateNaissance(updatedPatient.getDateNaissance());
                    patient.setSex(updatedPatient.getSex());
                    patient.setAdresse(updatedPatient.getAdresse());
                    patient.setTelephone(updatedPatient.getTelephone());
                    patient.setCodeAPCI(updatedPatient.getCodeAPCI());
                    return ResponseEntity.ok(patientRepository.save(patient));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!patientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        patientRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
