package sn.edu.ept.milia.VenteVeloApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.VenteVeloApi.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}
