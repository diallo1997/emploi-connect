package sn.inw.gestioncv.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Langue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOM_LANGUE", length = 50, nullable = false)
    private String nomLangue;
    @Column(name = "NIVEAU_LANGUE", length = 50, nullable = true)
    private String niveauLangue;

    @JsonIgnore
    @ManyToMany(mappedBy = "langues")
    private Set<Cv> cvs;
}
