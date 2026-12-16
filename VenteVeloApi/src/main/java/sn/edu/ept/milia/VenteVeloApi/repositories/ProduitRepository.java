package sn.edu.ept.milia.VenteVeloApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.VenteVeloApi.entities.Produit;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    @Query("select p from Produit p" +
            " where p.nom like %:txt%" +
            " or p.marque.nom like %:txt%" +
            " or p.categorie.nom like %:txt%")
    List<Produit> search(@Param("txt") String txt);
}
