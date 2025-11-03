package sn.inw.gestioncv.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Experience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "NOM_ENTREPRISE", length = 50, nullable = false)
    private String nomEntreprise;

    @Column(name = "POSTE", length = 50, nullable = false)
    private String titrePoste;

    @Column(name = "TACHES", length = 200, nullable = false)
    private String taches;
    @Column(name = "DATE_DEBUT", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDEBUT;
    @Column(name = "DATE_FIN", nullable = true)
    @Temporal(TemporalType.DATE)
    private Date dateFIN;

    @ManyToOne
    private Cv cv;


}
