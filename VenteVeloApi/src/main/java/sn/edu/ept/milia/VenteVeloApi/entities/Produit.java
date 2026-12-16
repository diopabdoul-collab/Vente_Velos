package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "produit", catalog = "production")
public class Produit {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @ManyToOne
    @JoinColumn(name = "MARQUE_ID", nullable = false)
    private Marque marque;

    @ManyToOne
    @JoinColumn(name = "CATEGORIE_ID", nullable = false)
    private Categorie categorie;

    @Column(name = "ANNEE_MODEL", nullable = false)
    private Short anneeModel;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;
}
