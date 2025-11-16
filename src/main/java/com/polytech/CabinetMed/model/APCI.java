package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class APCI {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAPCI;

    private String nomDocteur;
    private String specialite;
    private String teleCabinet;
    private String codeAPCI;
    private LocalDate date;
    private Double tauxCouverture;

    @OneToOne
    @JoinColumn(name = "consultation_id")
    private Consultation consultation;

    public String getNomDocteur() {
        return nomDocteur;
    }

    public void setNomDocteur(String nomDocteur) {
        this.nomDocteur = nomDocteur;
    }
}
