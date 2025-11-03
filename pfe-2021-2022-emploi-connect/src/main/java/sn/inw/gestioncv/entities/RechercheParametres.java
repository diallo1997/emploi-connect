package sn.inw.gestioncv.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RechercheParametres {
    private String poste;
    private String lieu;
    private String type;
    private String experience;
    private Double minValue;
    private Double maxValue;
    private Date datePublication;
    private Date dateLimite;
}
