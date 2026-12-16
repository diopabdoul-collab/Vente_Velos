package sn.edu.ept.milia.VenteVeloApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.VenteVeloApi.dto.StockMagasinDto;
import sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto;
import sn.edu.ept.milia.VenteVeloApi.repositories.StockRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class StockService {

    private final StockRepository stockRepository;

    public List<StockProduitDto> getStockRestantParProduit() {
        return stockRepository.findStockRestantParProduit();
    }

    public Optional<StockProduitDto> getStockRestantByProduitId(Integer produitId) {
        return stockRepository.findStockRestantByProduitId(produitId);
    }

    public List<StockMagasinDto> getStockParMagasinPourProduit(Integer produitId) {
        return stockRepository.findByProduitId(produitId).stream()
                .map(StockMagasinDto::from)
                .toList();
    }
}
