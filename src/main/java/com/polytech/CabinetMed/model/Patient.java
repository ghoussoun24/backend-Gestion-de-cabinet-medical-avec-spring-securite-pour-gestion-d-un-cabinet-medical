package com.polytech.CabinetMed.model;



import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPatient;

    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String sex;
    private String adresse;
    private String telephone;
    private String codeAPCI;
}
