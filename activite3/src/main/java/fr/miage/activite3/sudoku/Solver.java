package fr.miage.activite3.sudoku;

/** Interface de résolveur de Sudoku. */
public interface Solver {
    /** Résout la grille donnée (in-place ou copie selon l'implémentation).
     * @param grid grille à résoudre
     * @return true si une solution a été trouvée.
     */
    boolean solve(Grid grid);
}
