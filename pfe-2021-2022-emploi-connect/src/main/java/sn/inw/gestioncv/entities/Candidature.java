package sn.inw.gestioncv.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "CV", length = 255, nullable = false)
    private String cv;

    @Column(name = "LETTRE_DE_MOTIVATION", length = 255, nullable = true)
    private String lettreDeMotivation;

    @Column(name = "DATE_SOUMISSION", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateSoumission;
    @Column(name = "etat", length = 10, nullable = true)
    private String etat;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "offre_id", nullable = false)
    private Offre offre;
}
