package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class ArticleCommandeId implements Serializable {

    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;
}
