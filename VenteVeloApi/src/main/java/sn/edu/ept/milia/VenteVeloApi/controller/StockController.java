package sn.edu.ept.milia.VenteVeloApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.VenteVeloApi.dto.StockMagasinDto;
import sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto;
import sn.edu.ept.milia.VenteVeloApi.services.StockService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService stockService;

    @Operation(
            summary = "Stock restant par produit",
            description = "Retourne le stock restant total (tous magasins confondus) pour chaque produit"
    )
    @GetMapping
    public List<StockProduitDto> getStockRestantParProduit() {
        return stockService.getStockRestantParProduit();
    }

    @Operation(
            summary = "Stock restant d'un produit",
            description = "Retourne le stock restant total pour un produit donné"
    )
    @GetMapping("/{produitId}")
    public StockProduitDto getStockRestantByProduitId(@PathVariable Integer produitId) {
        return stockService.getStockRestantByProduitId(produitId).orElse(null);
    }

    @Operation(
            summary = "Détail du stock par magasin pour un produit",
            description = "Retourne la quantité restante dans chaque magasin pour un produit donné"
    )
    @GetMapping("/{produitId}/magasins")
    public List<StockMagasinDto> getStockParMagasin(@PathVariable Integer produitId) {
        return stockService.getStockParMagasinPourProduit(produitId);
    }
}
