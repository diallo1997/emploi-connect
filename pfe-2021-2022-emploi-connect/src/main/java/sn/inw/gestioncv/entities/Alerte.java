package sn.inw.gestioncv.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alerte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "TITRE_DU_POSTE", length = 50, nullable = false)
    private String titreDuPoste;

    @Column(name = "SECTEUR_ACTIVITE", length = 50, nullable = true)
    private String secteurActivite;

    @Column(name = "TYPE_CONTRAT", length = 50, nullable = true)
    private String typeContrat;
    @Column(name = "LOCALISATION", length = 50, nullable = true)
    private String localisation;
    @Column(name = "SALAIRE", length = 50, nullable = true)
    private Double salaire;
    @Column(name = "NOMBRE_ANNEE_EXPERIENCE", length = 50, nullable = true)
    private int anneeExperience;
    @ManyToOne
    private User user;

}
