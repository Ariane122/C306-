# Rapport PDF — Activité 3 (modèle à convertir en PDF)

## 1. Intégration continue (Jenkins)
- Screenshots attendus : Checkstyle, PMD, SpotBugs, JaCoCo, JUnit, PITest (tous OK, zéro erreur).
- Note sur suppressions éventuelles (MagicNumber dans tests) documentées dans Checkstyle.

## 2. Tests du Solver
- Jeux de tests:
  - 9x9 proche de la solution (temps court).
  - 16x16 légère (non perf) pour valider la progression.
- Chargement via `GridParser.parseResource(...)`.

## 3. Implémentations
- `BacktrackingSolver` : DFS récursif simple.
- `HeuristicSolver` : MRV pour réduire la branche.
- `SudokuGrid` : vérifications de contraintes (ligne/colonne/bloc).

## 4. Couverture & mutation
- JaCoCo : classes principales couvertes par les tests.
- PITest : mutations clés tuées (conditions de validité, placements).

## 5. Performances
- Métriques (Jenkins Console / Stage Logs) : temps moyen pour 9x9 ; comparaison 16x16 ; remarque sur 25x25 si ajouté.
- Refactorings : MRV, ordre de parcours, copie légère de grille.

## 6. Conclusion
- Pipeline propre, qualité conforme, tests robustes.
- Heuristique MRV améliore sensiblement le temps vs baseline.
