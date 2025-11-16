package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Ordonnance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOrdonnance;

    private LocalDate date;
    private String nomMedicament;
    private String formMedicament;

    @ManyToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;
}
