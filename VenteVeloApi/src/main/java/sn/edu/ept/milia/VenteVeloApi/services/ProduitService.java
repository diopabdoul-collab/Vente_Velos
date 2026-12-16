package sn.edu.ept.milia.VenteVeloApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.VenteVeloApi.dto.ProduitSimple;
import sn.edu.ept.milia.VenteVeloApi.entities.Produit;
import sn.edu.ept.milia.VenteVeloApi.repositories.ProduitRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public List<ProduitSimple> search(String txt) {
        List<Produit> produits = txt == null || txt.isBlank()
                ? getAllProduits()
                : produitRepository.search(txt);

        return produits.stream()
                .map(ProduitSimple::from)
                .toList();
    }

    public Optional<ProduitSimple> findById(Integer id) {
        return produitRepository.findById(id)
                .map(ProduitSimple::from);
    }
}
