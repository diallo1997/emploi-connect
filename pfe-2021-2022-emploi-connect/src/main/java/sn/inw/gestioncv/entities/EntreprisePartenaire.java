package sn.inw.gestioncv.entities;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.Collection;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntreprisePartenaire {
    @Id
    private Long id;
    @Column(name = "NOM", length = 50, nullable = false)
    private String nom;
    @Column(name = "ADRESSE", length = 50, nullable = false)
    private String adresse;
    @Column(name = "EMAIL", length = 50, nullable = false)
    private String email;
    @Column(name = "TELEPHONE", length = 10, nullable = true)
    private String numero;

}
