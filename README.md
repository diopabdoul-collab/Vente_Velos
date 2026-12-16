# Vente_Velos — API REST Spring Boot (Devoir 1 — Web Services)

Projet académique **EPT / MILIA** : API REST de gestion des ventes de vélos (produits, employés, magasins, clients, commandes et stocks) développée avec **Spring Boot** et **Spring Data JPA**.

## Structure du projet

- `VenteVeloApi/` : Code source de l'application Spring Boot (Maven Wrapper `./mvnw`)
  - `entities/` : Modèle JPA (`Produit`, `Categorie`, `Marque`, `Stock`, `Magasin`, `Employe`, `Client`, `Personne`, `Commande`, `ArticleCommande`, `Adresse`)
  - `dto/` : DTOs de réponse (`ProduitSimple`, `EmployeSimple`, `StockMagasinDto`, `StockProduitDto`)
  - `repositories/` : Interfaces Spring Data JPA
  - `services/` : Logique métier (`ProduitService`, `EmployeService`, `StockService`)
  - `controller/` : Contrôleurs REST (`ProduitController`, `EmployeController`, `StockController`)

## Lancement rapide

1. Vérifier la configuration de la base de données dans `VenteVeloApi/src/main/resources/application.yaml`.
2. Lancer l'application depuis le dossier `VenteVeloApi` :

```bash
cd VenteVeloApi
./mvnw spring-boot:run
```

*(Sous Windows : `.\mvnw.cmd spring-boot:run`)*

## Auteur

**Abdoul DIOP** — EPT / MILIA
