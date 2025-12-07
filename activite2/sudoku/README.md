# Exercice 3 : Sudoku (gabarit)

Ce dossier contient le squelette pour l'exercice 3. Ajoutez les JARs fournis dans `sudoku/lib/` :
- sudokulib-1.1.jar
- sudokulib-1.1-javadoc.jar
- sudokulib-1.1-sources.jar

Puis, dans le `pom.xml` racine, décommentez la dépendance `sudokulib` (scope=system).

## À implémenter
- `ValeurDeCaseAsChar` implémentant l'interface `ValeurDeCase` de la bibliothèque fournie.
- `GrilleImpl` implémentant l'interface `Grille` (dimension 9, valeurs autorisées, règles de lignes/colonnes/blocs).

## Idées de tests (TDD)
- Lecture d'une grille via `GrilleParser` (ressources dans le JAR).
- `setValeur(x,y,val)` refuse une valeur illégale (null, hors alphabet autorisé).
- Conflits détectés (même valeur en ligne, colonne, ou sous-grille 3x3).
- `getValeur(x,y)` retourne ce qui a été posé.
- `isComplete()` sur une grille pleine et valide.
- Les mauvaises implémentations fournies par la lib doivent être invalidées par vos tests (activité 3).

> Remarque : les interfaces ne doivent pas être copiées dans le dépôt.
