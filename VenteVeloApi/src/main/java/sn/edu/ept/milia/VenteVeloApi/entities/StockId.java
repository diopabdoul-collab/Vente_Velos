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
public class StockId implements Serializable {

    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Column(name = "PRODUIT_ID")
    private Integer produitId;
}
