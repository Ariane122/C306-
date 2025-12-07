package fr.miage.activite3.sudoku;

import java.util.ArrayList;
import java.util.List;

/** Résolveur avec heuristique MRV (Minimum Remaining Values). */
public final class HeuristicSolver implements Solver {
    /** Constructeur par défaut. */
    public HeuristicSolver() {
    }

    @Override
    public boolean solve(final Grid grid) {
        final int n = grid.dimension();
        int bestR = -1;
        int bestC = -1;
        int bestCount = Integer.MAX_VALUE;
        List<Character> bestCandidates = null;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid.get(r, c) == null) {
                    final List<Character> cand = new ArrayList<>();
                    if (grid instanceof SudokuGrid sg) {
                        for (final char v : grid.alphabet()) {
                            if (sg.isValidPlacement(r, c, v)) {
                                cand.add(v);
                            }
                        }
                    }
                    if (cand.isEmpty()) {
                        return false;
                    }
                    if (cand.size() < bestCount) {
                        bestCount = cand.size();
                        bestR = r;
                        bestC = c;
                        bestCandidates = cand;
                        if (bestCount == 1) {
                            break;
                        }
                    }
                }
            }
        }
        if (bestR == -1) {
            return true; // pas de case vide
        }

        for (final char v : bestCandidates) {
            grid.set(bestR, bestC, v);
            if (solve(grid)) {
                return true;
            }
            grid.set(bestR, bestC, null);
        }
        return false;
    }
}
