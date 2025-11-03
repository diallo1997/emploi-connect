package sn.inw.gestioncv.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOM_REFERENT", length = 50, nullable = false)
    private String nomReferent;

    @Column(name = "PROFESSION_REFERENT", length = 50, nullable = true)
    private String profession;

    @Column(name = "EMAIL_REFERENT", length = 50, nullable = true)
    private String nomEntreprise;

    @Column(name = "TELEPHONE_REFERENT", length = 10, nullable = true)
    private String numero;

    @ManyToMany(mappedBy = "references")
    private Collection<Cv> cvs;
}
