package fr.miage.activite3.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GridParserTest {

    @Test
    @DisplayName("Parse une grille 9x9 depuis une ressource")
    void testParse9x9() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid9x9_easy.txt");
        assertNotNull(grid);
        assertEquals(9, grid.dimension());
    }

    @Test
    @DisplayName("Parse une grille 16x16 depuis une ressource")
    void testParse16x16() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid16x16_light.txt");
        assertNotNull(grid);
        assertEquals(16, grid.dimension());
    }

    @Test
    @DisplayName("Exception si ressource introuvable")
    void testResourceNotFound() {
        assertThrows(IOException.class, () -> {
            GridParser.parseResource("/grids/nonexistent.txt");
        });
    }

    @Test
    @DisplayName("Test avec grille déjà complète")
    void testParseSolved() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid9x9_solved.txt");
        assertNotNull(grid);
        assertEquals(9, grid.dimension());
        assertTrue(grid.isComplete());
    }

    @Test
    @DisplayName("Parse une grille 25x25")
    void testParse25x25() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid25x25_light.txt");
        assertNotNull(grid);
        assertEquals(25, grid.dimension());
    }

    @Test
    @DisplayName("Parse une grille avec lignes vides (ignorées)")
    void testParseWithEmptyLines() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid_with_empty_lines.txt");
        assertNotNull(grid);
        assertEquals(9, grid.dimension());
    }

    @Test
    @DisplayName("Exception si lignes de longueurs différentes")
    void testInvalidLineLength() {
        assertThrows(IOException.class, () -> {
            GridParser.parseResource("/grids/grid_invalid_length.txt");
        });
    }

    @Test
    @DisplayName("Test avec alphabet personnalisé (dimension autre que 9, 16, 25)")
    void testCustomAlphabet() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '4'; c++) {
            alphabet.add(c);
        }
        final String data = "1234\n"
                + "3412\n"
                + "2143\n"
                + "4321\n";
        final SudokuGrid grid = new SudokuGrid(4, alphabet, data);
        assertEquals(4, grid.dimension());
    }

    @Test
    @DisplayName("Test avec alphabet personnalisé nécessitant lettres")
    void testCustomAlphabetWithLetters() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        for (char c = 'A'; c <= 'G'; c++) {
            alphabet.add(c);
        }
        final String data = createGridData(16);
        final SudokuGrid grid = new SudokuGrid(16, alphabet, data);
        assertEquals(16, grid.dimension());
    }

    private String createGridData(final int size) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(".".repeat(size)).append("\n");
        }
        return sb.toString();
    }

    @Test
    @DisplayName("Exception si grille non carrée")
    void testNonSquareGrid() {
        assertThrows(IOException.class, () -> {
            GridParser.parseResource("/grids/grid_invalid_count.txt");
        });
    }

    @Test
    @DisplayName("Exception si fichier vide")
    void testEmptyFile() {
        assertThrows(IOException.class, () -> {
            GridParser.parseResource("/grids/grid_empty.txt");
        });
    }
}

