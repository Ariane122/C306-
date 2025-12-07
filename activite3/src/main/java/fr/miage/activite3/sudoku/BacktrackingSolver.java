package fr.miage.activite3.sudoku;

/** Résolveur récursif par backtracking (parcours en profondeur). */
public final class BacktrackingSolver implements Solver {
    /** Constructeur par défaut. */
    public BacktrackingSolver() {
    }

    @Override
    public boolean solve(final Grid grid) {
        final int n = grid.dimension();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid.get(r, c) == null) {
                    for (final char v : grid.alphabet()) {
                        if (grid instanceof SudokuGrid sg
                                && sg.isValidPlacement(r, c, v)) {
                            grid.set(r, c, v);
                            if (solve(grid)) {
                                return true;
                            }
                            grid.set(r, c, null);
                        }
                    }
                    return false; // aucun symbole convenable
                }
            }
        }
        return true; // rempli
    }
}
