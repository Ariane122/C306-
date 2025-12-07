# Activité 3 — Corrigé-type (Sudoku, Jenkins, Qualité)

## Arborescence
activite3/pom.xml
activite3/src/main/java/fr/miage/activite3/sudoku/...
activite3/src/test/java/fr/miage/activite3/sudoku/...
activite3/src/test/resources/grids/...
activite3/Jenkinsfile

## Commandes locales
mvn -q -DskipTests=false clean verify
mvn -q site
mvn -q -DskipTests=false org.pitest:pitest-maven:mutationCoverage

Rapports: target/site (Checkstyle/PMD/SpotBugs/Jacoco), target/pit-reports (PITest).

## Jenkins
- Utiliser le Jenkinsfile fourni (pipeline declarative).
- Publie JUnit, archive site, et enregistre Checkstyle/PMD/SpotBugs via Warnings NG.
- Fournir des copies d'écran des vues Jenkins (post-exécution) dans le PDF final.

## Performances
- Mesurez sur 9x9, 16x16, 25x25 (selon disponibilités des grilles).
- Comparez BacktrackingSolver (baseline) et HeuristicSolver (MRV).
- Notez CPU/mémoire (console Jenkins) et temps de résolution.
