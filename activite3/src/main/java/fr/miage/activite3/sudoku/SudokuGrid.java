package fr.miage.activite3.sudoku;

import java.util.Objects;
import java.util.Set;

/** Implémentation simple d'une grille Sudoku. */
public final class SudokuGrid implements Grid {
    /** Dimension de la grille. */
    private final int n;
    /** Taille d'un bloc (sqrt(n)). */
    private final int block;
    /** Alphabet autorisé. */
    private final Set<Character> alphabet;
    /** Cellules de la grille. */
    private final Character[][] cells;
    /** Indique si chaque cellule est modifiable. */
    private final boolean[][] mutable;

    /** Construit une grille depuis une chaîne de N lignes de N caractères.
     * @param dimension dimension de la grille (ex: 9 pour 9x9)
     * @param allowedAlphabet ensemble des caractères autorisés
     * @param data chaîne contenant N lignes de N caractères ('.' pour vide)
     */
    public SudokuGrid(final int dimension,
            final Set<Character> allowedAlphabet, final String data) {
        this.n = dimension;
        this.block = (int) Math.round(Math.sqrt(dimension));
        this.alphabet = Set.copyOf(allowedAlphabet);
        this.cells = new Character[dimension][dimension];
        this.mutable = new boolean[dimension][dimension];
        final String[] lines = data.split("\n");
        if (lines.length != dimension) {
            throw new IllegalArgumentException(
                    "Données incompatibles avec n=" + dimension);
        }
        for (int r = 0; r < dimension; r++) {
            if (lines[r].length() != dimension) {
                throw new IllegalArgumentException("Ligne " + r + " invalide");
            }
            for (int c = 0; c < dimension; c++) {
                final char ch = lines[r].charAt(c);
                if (ch == '.') {
                    cells[r][c] = null;
                    mutable[r][c] = true;
                } else {
                    if (!allowedAlphabet.contains(ch)) {
                        throw new IllegalArgumentException(
                                "Symbole interdit: " + ch);
                    }
                    cells[r][c] = ch;
                    mutable[r][c] = false;
                }
            }
        }
    }

    private SudokuGrid(final SudokuGrid other) {
        this.n = other.n;
        this.block = other.block;
        this.alphabet = other.alphabet;
        this.cells = new Character[n][n];
        this.mutable = new boolean[n][n];
        for (int r = 0; r < n; r++) {
            System.arraycopy(other.cells[r], 0, this.cells[r], 0, n);
            System.arraycopy(other.mutable[r], 0, this.mutable[r], 0, n);
        }
    }

    @Override
    public int dimension() {
        return n;
    }
    @Override
    public Set<Character> alphabet() {
        return Set.copyOf(alphabet);
    }
    @Override
    public Character get(final int row, final int col) {
        return cells[row][col];
    }
    @Override
    public boolean isMutable(final int row, final int col) {
        return mutable[row][col];
    }

    @Override
    public void set(final int row, final int col, final Character v) {
        if (!mutable[row][col]) {
            throw new IllegalStateException("Case non modifiable");
        }
        if (v != null && !alphabet.contains(v)) {
            throw new IllegalArgumentException("Symbole interdit");
        }
        cells[row][col] = v;
    }

    @Override
    public boolean isComplete() {
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (cells[r][c] == null || !isValidAt(r, c, cells[r][c])) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean isValidPlacement(final int row, final int col, final Character v) {
        if (v == null) {
            return true;
        }
        // ligne/colonne
        for (int i = 0; i < n; i++) {
            if (i != col && Objects.equals(cells[row][i], v)) {
                return false;
            }
            if (i != row && Objects.equals(cells[i][col], v)) {
                return false;
            }
        }
        // bloc
        final int br = (row / block) * block;
        final int bc = (col / block) * block;
        for (int r = br; r < br + block; r++) {
            for (int c = bc; c < bc + block; c++) {
                if ((r != row || c != col) && Objects.equals(cells[r][c], v)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidAt(final int row, final int col, final Character v) {
        if (v == null) {
            return false;
        }
        return isValidPlacement(row, col, v);
    }

    @Override
    public Grid copy() {
        return new SudokuGrid(this);
    }
}
