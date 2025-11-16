package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFact;

    private LocalDate date;
    private Double montant;
    private String status;

    @OneToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
