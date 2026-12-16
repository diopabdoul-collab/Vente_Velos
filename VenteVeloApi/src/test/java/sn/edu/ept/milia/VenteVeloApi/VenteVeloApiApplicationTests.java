package sn.edu.ept.milia.VenteVeloApi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import sn.edu.ept.milia.VenteVeloApi.dto.EmployeSimple;
import sn.edu.ept.milia.VenteVeloApi.dto.ProduitSimple;
import sn.edu.ept.milia.VenteVeloApi.dto.StockProduitDto;
import sn.edu.ept.milia.VenteVeloApi.entities.Client;
import sn.edu.ept.milia.VenteVeloApi.entities.Magasin;
import sn.edu.ept.milia.VenteVeloApi.entities.Personne;
import sn.edu.ept.milia.VenteVeloApi.repositories.ClientRepository;
import sn.edu.ept.milia.VenteVeloApi.repositories.MagasinRepository;
import sn.edu.ept.milia.VenteVeloApi.services.EmployeService;
import sn.edu.ept.milia.VenteVeloApi.services.ProduitService;
import sn.edu.ept.milia.VenteVeloApi.services.StockService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class VenteVeloApiApplicationTests {

	@Autowired
	private EmployeService employeService;

	@Autowired
	private ProduitService produitService;

	@Autowired
	private StockService stockService;

	@Autowired
	private ClientRepository clientRepository;

	@Autowired
	private MagasinRepository magasinRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testListeEmployesEtHeritagePersonne() {
		List<EmployeSimple> employes = employeService.search(null);
		assertThat(employes).isNotEmpty();
		assertThat(employes.getFirst().prenom()).isNotBlank();
		assertThat(employes.getFirst().nom()).isNotBlank();
		assertThat(employes.getFirst().email()).isNotBlank();
		assertThat(employes.getFirst().magasin()).isNotBlank();
	}

	@Test
	void testListeProduits() {
		List<ProduitSimple> produits = produitService.search(null);
		assertThat(produits).hasSize(321);
		assertThat(produits.getFirst().nom()).isNotBlank();
		assertThat(produits.getFirst().marque()).isNotBlank();
		assertThat(produits.getFirst().categorie()).isNotBlank();
	}

	@Test
	void testStockRestantParProduit() {
		List<StockProduitDto> stocks = stockService.getStockRestantParProduit();
		assertThat(stocks).hasSize(321);
		// Produit 1 : 27 (magasin 1) + 14 (magasin 2) + 14 (magasin 3) = 55
		StockProduitDto produit1 = stocks.stream()
				.filter(s -> s.produitId().equals(1))
				.findFirst()
				.orElseThrow();
		assertThat(produit1.stockRestant()).isEqualTo(55L);
	}

	@Test
	void testClientEtMagasinAvecAdresseEmbarquee() {
		List<Client> clients = clientRepository.findAll();
		assertThat(clients).isNotEmpty();
		Client client = clients.getFirst();
		assertThat(client).isInstanceOf(Personne.class);
		assertThat(client.getPrenom()).isNotBlank();
		assertThat(client.getAdresse()).isNotNull();
		assertThat(client.getAdresse().getVille()).isNotBlank();

		List<Magasin> magasins = magasinRepository.findAll();
		assertThat(magasins).hasSize(3);
		Magasin magasin = magasins.getFirst();
		assertThat(magasin.getAdresse()).isNotNull();
		assertThat(magasin.getAdresse().getVille()).isNotBlank();
		assertThat(magasin.getAdresse().getCodeZip()).isNotBlank();
	}

}
