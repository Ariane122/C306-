package fr.miage.activite3.sudoku;

import java.util.Set;

/** Interface minimale de grille Sudoku (dimension N x N). */
public interface Grid {
    /** Retourne la dimension de la grille.
     * @return dimension (ex: 9 pour 9x9, 16 pour 16x16).
     */
    int dimension();

    /** Retourne l'alphabet autorisé pour cette grille.
     * @return alphabet autorisé (ex: '1'..'9' pour 9x9).
     */
    Set<Character> alphabet();

    /** Retourne la valeur à la position spécifiée.
     * @param row ligne (0-indexée)
     * @param col colonne (0-indexée)
     * @return valeur à (row,col) ou null si vide.
     */
    Character get(int row, int col);

    /** Pose la valeur v à la position spécifiée.
     * @param row ligne (0-indexée)
     * @param col colonne (0-indexée)
     * @param v valeur à poser (ou null pour vider)
     */
    void set(int row, int col, Character v);

    /** Vérifie si la case est modifiable.
     * @param row ligne (0-indexée)
     * @param col colonne (0-indexée)
     * @return true si la case est modifiable (pas un indice initial).
     */
    boolean isMutable(int row, int col);

    /** Vérifie si la grille est complète et valide.
     * @return true si la grille est entièrement remplie et valide.
     */
    boolean isComplete();

    /** Crée une copie profonde de la grille.
     * @return une copie profonde de la grille.
     */
    Grid copy();
}
