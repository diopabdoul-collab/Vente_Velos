package sn.edu.ept.milia.VenteVeloApi.dto;

import sn.edu.ept.milia.VenteVeloApi.entities.Stock;

public record StockMagasinDto(
        Integer magasinId,
        String magasinNom,
        Integer produitId,
        String produitNom,
        Integer quantite) {

    public static StockMagasinDto from(Stock s) {
        return new StockMagasinDto(
                s.getMagasin() == null ? null : s.getMagasin().getId(),
                s.getMagasin() == null ? null : s.getMagasin().getNom(),
                s.getProduit() == null ? null : s.getProduit().getId(),
                s.getProduit() == null ? null : s.getProduit().getNom(),
                s.getQuantite()
        );
    }
}
