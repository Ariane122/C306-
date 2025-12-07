package fr.miage.activite3.sudoku;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

/** Lecteur de grille depuis un fichier texte de ressources.
 * Format: N lignes, chaque ligne avec N caractères ('.' pour vide).
 */
public final class GridParser {
    /** Constante pour la dimension 9x9. */
    private static final int DIMENSION_9 = 9;
    /** Constante pour la dimension 16x16. */
    private static final int DIMENSION_16 = 16;
    /** Constante pour la dimension 25x25. */
    private static final int DIMENSION_25 = 25;

    private GridParser() { }

    /** Parse une grille depuis une ressource du classpath.
     * @param resource chemin de la ressource (ex: "/grids/easy.txt")
     * @return grille parsée
     * @throws IOException si la ressource n'existe pas ou est invalide
     */
    public static Grid parseResource(final String resource) throws IOException {
        try (InputStream in = GridParser.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IOException("Ressource introuvable: " + resource);
            }
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                final StringBuilder sb = new StringBuilder();
                int n = -1;
                int count = 0;
                while ((line = br.readLine()) != null) {
                    line = line.strip();
                    if (line.isEmpty()) {
                        continue;
                    }
                    if (n < 0) {
                        final int lineLength = line.length();
                        n = lineLength;
                    } else if (line.length() != n) {
                        throw new IOException(
                                "Lignes de longueurs différentes");
                    }
                    sb.append(line).append('\n');
                    count++;
                }
                if (n <= 0 || count != n) {
                    throw new IOException("Grille non carrée N x N");
                }
                return gridFromString(sb.toString(), n);
            }
        }
    }

    private static Grid gridFromString(final String data, final int n) {
        final Set<Character> alphabet = new HashSet<>();
        if (n == DIMENSION_9) {
            for (char c = '1'; c <= '9'; c++) {
                alphabet.add(c);
            }
        } else if (n == DIMENSION_16) {
            for (char c = '0'; c <= '9'; c++) {
                alphabet.add(c);
            }
            for (char c = 'A'; c <= 'F'; c++) {
                alphabet.add(c);
            }
        } else if (n == DIMENSION_25) {
            for (char c = 'A'; c <= 'Y'; c++) {
                alphabet.add(c);
            }
        } else {
            // Définit un alphabet simple: chiffres puis lettres si besoin
            for (char c = '1'; c <= '9' && alphabet.size() < n; c++) {
                alphabet.add(c);
            }
            for (char c = 'A'; alphabet.size() < n && c <= 'Z'; c++) {
                alphabet.add(c);
            }
        }
        return new SudokuGrid(n, alphabet, data);
    }
}
