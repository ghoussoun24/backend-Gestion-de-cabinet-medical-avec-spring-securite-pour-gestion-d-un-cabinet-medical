package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Assurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAssurance;

    private String type;
    private LocalDate dateValidite;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
