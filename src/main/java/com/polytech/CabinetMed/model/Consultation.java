package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idConsultation;

    private LocalDate date;
    private String diagnostic;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL)
    private List<Ordonnance> ordonnances;

    @OneToOne(mappedBy = "consultation", cascade = CascadeType.ALL)
    private APCI apci;
}
