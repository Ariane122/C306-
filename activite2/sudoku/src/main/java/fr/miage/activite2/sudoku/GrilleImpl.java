package fr.miage.activite2.sudoku;

import java.util.HashSet;
import java.util.Set;

// Implémentation d'exemple (adapter aux signatures exactes de l'interface Grille du JAR).
public class GrilleImpl /* implements Grille */ {

    public static final int DIMENSION = 9;
    private final Character[][] cases = new Character[DIMENSION][DIMENSION];

    public int getDimension() {
        return DIMENSION;
    }

    public Set<Character> getValeursAutorisees() {
        Set<Character> s = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            s.add(c);
        }
        return s;
    }

    public Character getValeur(final int x, final int y) {
        return cases[x][y];
    }

    public void setValeur(final int x, final int y, final Character v) {
        if (v == null || !getValeursAutorisees().contains(v)) {
            throw new IllegalArgumentException("Valeur interdite: " + v);
        }
        // vérif lignes/colonnes
        for (int i = 0; i < DIMENSION; i++) {
            if (v.equals(cases[x][i]) || v.equals(cases[i][y])) {
                throw new IllegalStateException("Conflit de valeur");
            }
        }
        // vérif bloc 3x3
        int bx = (x / 3) * 3;
        int by = (y / 3) * 3;
        for (int i = bx; i < bx + 3; i++) {
            for (int j = by; j < by + 3; j++) {
                if (v.equals(cases[i][j])) {
                    throw new IllegalStateException("Conflit de valeur (bloc)");
                }
            }
        }
        cases[x][y] = v;
    }

    public boolean isComplete() {
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                if (cases[i][j] == null) {
                    return false;
                }
            }
        }
        return true;
    }
}
