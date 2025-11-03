package sn.inw.gestioncv.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Collection;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOM_FORMATION", length = 50, nullable = false)
    private String nomFormation;
    @Column(name = "ETABLISSEMENT", length = 50, nullable = false)
    private String etablissement;
    @Column(name = "DOMAINE", length = 50, nullable = false)
    private String domaine;
    @Column(name = "NIVEAU", length = 50, nullable = true)
    private String niveau;
    @Column(name = "DATE_DEBUT", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDEBUT;
    @Column(name = "DATE_FIN", nullable = true)
    @Temporal(TemporalType.DATE)
    private Date dateFIN;

    @ManyToMany(mappedBy = "formations")
    private Collection<Cv> cvs;
}
