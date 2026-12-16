package sn.edu.ept.milia.VenteVeloApi.dto;

public record StockProduitDto(
        Integer produitId,
        String produitNom,
        Long stockRestant) {
}
