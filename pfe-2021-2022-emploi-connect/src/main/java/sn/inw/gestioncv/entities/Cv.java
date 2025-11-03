package sn.inw.gestioncv.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cv {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private long taille;
    private String chemin; // Le chemin du fichier du CV
    @OneToOne
    private User user;

    @OneToMany(mappedBy = "cv")
    private List<Experience> experiences;

    @ManyToMany
    @JoinTable(
            name = "cvs_formation",
            joinColumns = @JoinColumn(
                    name = "cv_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "formation_id", referencedColumnName = "id"))
    private List<Formation> formations;
    @ManyToMany
    @JoinTable(
            name = "cvs_competences",
            joinColumns = @JoinColumn(
                    name = "cv_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "competence_id", referencedColumnName = "id"))
    private List<Competence> competences;

    @ManyToMany
    @JoinTable(
            name = "cvs_references",
            joinColumns = @JoinColumn(
                    name = "cv_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "reference_id", referencedColumnName = "id"))
    private Set<Reference> references;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "cvs_langues",
            joinColumns = @JoinColumn(
                    name = "cv_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "langue_id", referencedColumnName = "id"))
    private Set<Langue> langues;

    @ManyToMany
    @JoinTable(
            name = "cvs_realisations",
            joinColumns = @JoinColumn(
                    name = "cv_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(
                    name = "realisation_id", referencedColumnName = "id"))
    private List<Realisation> realisations;

}
