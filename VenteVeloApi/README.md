# VenteVeloApi — Projet JPA (MILIA 2)

Application Spring Boot réalisée selon la structure de référence `ScolariteApi` pour la gestion des bases de données `production` et `vente` d'une entreprise de vente de vélos.

## 1. Restauration et sauvegarde des bases MySQL (`production` et `vente`)

### Restaurer les bases à partir du backup `vente_velos.sql`
Depuis le dossier parent contenant `vente_velos.sql` (adapter le chemin de `mysql.exe` si nécessaire, par exemple `C:\Program Files\MySQL\MySQL Server 8.4\bin\mysql.exe`) :

```powershell
# PowerShell
Get-Content ..\vente_velos.sql | & "C:\Program Files\MySQL\MySQL Server 8.4\bin\mysql.exe" -u root -p
```

Ou en invite de commandes (`cmd`) / Linux / macOS :
```bash
mysql -u root -p < vente_velos.sql
```

### Faire un backup des bases avec `mysqldump`
```bash
mysqldump -u root -p --databases production vente > backup_vente_velos.sql
```

## 2. Configuration Spring Boot & JPA

Fichier : `src/main/resources/application.yaml`
- Connexion par défaut à la base `vente` (`jdbc:mysql://localhost:3306/${DB_NAME:vente}`)
- Variables d'environnement supportées : `DB_NAME` (défaut `vente`), `DB_USER` (défaut `root`), `DB_PWD` (défaut vide)
- **Aucune stratégie `ddl-auto`** n'est configurée afin de ne pas altérer les bases existantes.
- Les deux bases `production` et `vente` sont adressées via `@Table(name = "...", catalog = "production")` et `@Table(name = "...", catalog = "vente")`.

## 3. Entités JPA, Héritage et `@Embedded`

- **Base `production`** : `Categorie`, `Marque`, `Produit`, `Stock` (clé composite `StockId`)
- **Base `vente`** : `Magasin`, `Client`, `Employe`, `Commande`, `ArticleCommande` (clé composite `ArticleCommandeId`)
- **Héritage (`@MappedSuperclass`)** : `Personne` regroupe `prenom`, `nom`, `email`, `telephone`, hérités par `Employe` et `Client` sans modifier le schéma de la base.
- **Objet embarqué (`@Embeddable` / `@Embedded`)** : `Adresse` regroupe `adresse`, `ville`, `etat`, `codeZip`, embarqué dans `Magasin` et `Client`.

## 4. Endpoints REST disponibles

Lancer l'application :
```powershell
$env:DB_PWD="votre_mot_de_passe"
.\mvnw.cmd spring-boot:run
```

Documentation interactive Swagger UI : `http://localhost:8090/swagger-ui.html`

- **Employés** :
  - `GET /employes` (paramètre optionnel `?search=...`)
  - `GET /employes/{id}`
- **Produits** :
  - `GET /produits` (paramètre optionnel `?search=...`)
  - `GET /produits/{id}`
- **Stock restant** :
  - `GET /stocks` : stock restant total (tous magasins confondus) pour chaque produit
  - `GET /stocks/{produitId}` : stock restant total pour un produit donné
  - `GET /stocks/{produitId}/magasins` : détail du stock par magasin pour un produit donné
