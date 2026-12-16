package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande", catalog = "vente")
public class ArticleCommande {

    @EmbeddedId
    private ArticleCommandeId id;

    @ManyToOne
    @MapsId("numeroCommande")
    @JoinColumn(name = "NUMERO_COMMANDE", nullable = false)
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;
}
