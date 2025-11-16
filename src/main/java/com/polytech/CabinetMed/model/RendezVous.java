package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRdv;

    private LocalDate date;
    private String statuts;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
