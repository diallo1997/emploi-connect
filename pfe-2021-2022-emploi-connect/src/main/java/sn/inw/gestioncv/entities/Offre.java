package sn.inw.gestioncv.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Offre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(name = "POSTE", nullable = false)
    private String poste;

    @NotBlank
    @Size(max = 200)
    @Column(name = "ORGANISATION", nullable = false)
    private String organisation;

    @Column(name = "NIVEAU_EXPERIENCE", nullable = false)
    private String experience;

    @Size(max = 50)
    @Column(name = "CONTRAT")
    private String typeContrat;

    @NotBlank
    @Size(max = 100)
    @Column(name = "LOCALISATION", nullable = false)
    private String localisation;

    @NotBlank
    @Column(name = "DESCRIPTION", nullable = false, length = 2000)
    private String description;

    @NotNull
    @Column(name = "SALAIRE")
    private double salaire;

    @Column(name = "NOMBRE_POSTES_VACANTS", columnDefinition = "int default 1")
    private Integer nombrePostesVacants;

    private String imageUrl; // Nouvelle colonne pour l'URL de l'image

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    private Date datePublication;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    private Date dateLimite;

    @ElementCollection
    @CollectionTable(name = "offre_responsabilites", joinColumns = @JoinColumn(name = "offre_id"))
    @Column(name = "responsabilite")
    private List<String> responsabilites;

    @ElementCollection
    @CollectionTable(name = "offre_qualifications", joinColumns = @JoinColumn(name = "offre_id"))
    @Column(name = "qualification")
    private List<String> qualifications;

    @ElementCollection
    @CollectionTable(name = "offre_avantages", joinColumns = @JoinColumn(name = "offre_id"))
    @Column(name = "avantage")
    private List<String> avantages;

    @JsonIgnore
    @OneToMany(mappedBy = "offre")
    private List<Candidature> candidatures;

    @JsonIgnore
    @ManyToOne
    private User user;
}
