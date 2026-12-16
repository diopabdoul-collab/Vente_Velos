package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stock", catalog = "production")
public class Stock {

    @EmbeddedId
    private StockId id;

    @ManyToOne
    @MapsId("magasinId")
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne
    @MapsId("produitId")
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;
}
