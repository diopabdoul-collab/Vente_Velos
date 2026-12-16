package sn.edu.ept.milia.VenteVeloApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.VenteVeloApi.dto.ProduitSimple;
import sn.edu.ept.milia.VenteVeloApi.services.ProduitService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService produitService;

    @Operation(
            summary = "Liste les produits",
            description = "Retourne la liste de tous les produits de l'entreprise"
    )
    @GetMapping
    public List<ProduitSimple> getAll(
            @RequestParam(required = false) String search) {
        return produitService.search(search);
    }

    @Operation(
            summary = "Détail d'un produit",
            description = "Retourne un produit à partir de son identifiant"
    )
    @GetMapping("/{id}")
    public ProduitSimple getById(@PathVariable Integer id) {
        return produitService.findById(id).orElse(null);
    }
}
