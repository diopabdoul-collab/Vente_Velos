package sn.edu.ept.milia.VenteVeloApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.VenteVeloApi.entities.Employe;

import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {

    @Query("select e from Employe e" +
            " where e.prenom like %:txt%" +
            " or e.nom like %:txt%" +
            " or e.email like %:txt%")
    List<Employe> search(@Param("txt") String txt);
}
