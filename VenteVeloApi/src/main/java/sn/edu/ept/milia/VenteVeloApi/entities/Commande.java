package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "commande", catalog = "vente")
public class Commande {

    @Id
    @Column(name = "NUMERO")
    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT", nullable = false)
    private Byte statut;

    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne
    @JoinColumn(name = "VENDEUR_ID", nullable = false)
    private Employe vendeur;
}
