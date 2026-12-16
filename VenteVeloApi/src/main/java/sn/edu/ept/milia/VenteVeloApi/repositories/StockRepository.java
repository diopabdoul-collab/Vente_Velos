package sn.edu.ept.milia.VenteVeloApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto;
import sn.edu.ept.milia.VenteVeloApi.entities.Stock;
import sn.edu.ept.milia.VenteVeloApi.entities.StockId;

import java.util.List;
import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, StockId> {

    @Query("select new sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto(" +
            "p.id, p.nom, coalesce(sum(s.quantite), 0L)) " +
            "from Produit p left join Stock s on s.produit = p " +
            "group by p.id, p.nom " +
            "order by p.id")
    List<StockProduitDto> findStockRestantParProduit();

    @Query("select new sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto(" +
            "p.id, p.nom, coalesce(sum(s.quantite), 0L)) " +
            "from Produit p left join Stock s on s.produit = p " +
            "where p.id = :produitId " +
            "group by p.id, p.nom")
    Optional<StockProduitDto> findStockRestantByProduitId(@Param("produitId") Integer produitId);

    List<Stock> findByProduitId(Integer produitId);
}
