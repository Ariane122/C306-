# Corrigé type — Activité 2 (Maven / Qualité / Couverture / Sudoku)

## Contenu
- **Ex.1** : `Calcul` + tests JUnit 5 (100% lignes / 100% branches sur la classe).
- **Ex.2** : `pom.xml` prêt avec Checkstyle, PMD, SpotBugs, JaCoCo, Javadoc, Site.
- **Ex.3** : gabarit Sudoku (ajouter vos JARs), exemples de tests et implémentations à adapter.

## Commande unique
```bash
mvn -q clean verify site
```
Cela compile le code, exécute les tests, génère Checkstyle/PMD/SpotBugs, JaCoCo et le site HTML (`target/site/index.html`).

## Rapports HTML générés (dans `target/site/`)
- `index.html` (accueil)
- `checkstyle.html`
- `pmd.html`
- `spotbugs.html`
- `jacoco/index.html` (couverture)
- `apidocs/index.html` (Javadoc)

## Couverture (Ex.1)
- **Pourquoi la couverture n’était pas complète au départ ?**
  - Pas de cas *division par zéro* (branche exception non couverte).
  - Pas de cas *note <= min* et *note >= max* (branches limites non couvertes).
  - Le constructeur privé n’était pas exécuté par les tests.
- **Amélioration apportée**
  - Ajout de `testDivisionByZero()`.
  - Ajout de 3 tests pour `noteBornee` : en dessous de min, au milieu, au-dessus de max.
  - Réflexion pour instancier le constructeur privé et couvrir la ligne.
- **Résultat attendu (JaCoCo)**
  - Classe `Calcul` : 100% **Lines** / 100% **Branches**.

## Sudoku (Ex.3)
- Placez `sudokulib-1.1.jar` dans `sudoku/lib/` puis décommentez la dépendance dans `pom.xml` (scope=system).
- Adaptez les signatures de `ValeurDeCaseAsChar` et `GrilleImpl` aux interfaces du JAR.
- Écrivez d’abord les tests (TDD), puis complétez l’implémentation jusqu’au vert.
