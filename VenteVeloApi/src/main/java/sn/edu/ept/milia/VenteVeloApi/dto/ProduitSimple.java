package sn.edu.ept.milia.VenteVeloApi.dto;

import sn.edu.ept.milia.VenteVeloApi.entities.Produit;

import java.math.BigDecimal;

public record ProduitSimple(
        Integer id,
        String nom,
        String marque,
        String categorie,
        Short anneeModel,
        BigDecimal prixDepart) {

    public static ProduitSimple from(Produit p) {
        return new ProduitSimple(
                p.getId(),
                p.getNom(),
                p.getMarque() == null ? null : p.getMarque().getNom(),
                p.getCategorie() == null ? null : p.getCategorie().getNom(),
                p.getAnneeModel(),
                p.getPrixDepart()
        );
    }
}
