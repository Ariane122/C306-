package fr.miage.activite3.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SudokuGridTest {

    @Test
    @DisplayName("Construction d'une grille 9x9 valide")
    void testConstruction9x9() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "123456789\n"
                + "456789123\n"
                + "789123456\n"
                + "234567891\n"
                + "567891234\n"
                + "891234567\n"
                + "345678912\n"
                + "678912345\n"
                + "912345678\n";
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertEquals(9, grid.dimension());
        assertTrue(grid.isComplete());
    }

    @Test
    @DisplayName("Construction avec cases vides")
    void testConstructionWithEmptyCells() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "1.3.5.7.9\n"
                + ".2.4.6.8.\n"
                + "3.5.7.9.1\n"
                + ".4.6.8.1.\n"
                + "5.7.9.1.3\n"
                + ".6.8.1.2.\n"
                + "7.9.1.3.5\n"
                + ".8.1.2.3.\n"
                + "9.1.2.3.4\n";
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertFalse(grid.isComplete());
        assertTrue(grid.isMutable(0, 1));
        assertFalse(grid.isMutable(0, 0));
    }

    @Test
    @DisplayName("Test des méthodes get et set")
    void testGetSet() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = ".........\n".repeat(9);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertNull(grid.get(0, 0));
        grid.set(0, 0, '1');
        assertEquals('1', grid.get(0, 0));
        grid.set(0, 0, null);
        assertNull(grid.get(0, 0));
    }

    @Test
    @DisplayName("Test de copy")
    void testCopy() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "1........\n"
                + ".........\n".repeat(8);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        final Grid copy = grid.copy();
        assertNotSame(grid, copy);
        assertEquals(grid.dimension(), copy.dimension());
        assertEquals(grid.get(0, 0), copy.get(0, 0));
        grid.set(1, 1, '2');
        assertNull(copy.get(1, 1));
    }

    @Test
    @DisplayName("Test de alphabet() retourne une copie")
    void testAlphabetReturnsCopy() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = ".........\n".repeat(9);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        final Set<Character> returned = grid.alphabet();
        assertNotSame(alphabet, returned);
        assertEquals(alphabet, returned);
    }

    @Test
    @DisplayName("Test exception: nombre de lignes incorrect")
    void testInvalidLineCount() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "123456789\n456789123\n";
        assertThrows(IllegalArgumentException.class, () -> {
            new SudokuGrid(9, alphabet, data);
        });
    }

    @Test
    @DisplayName("Test exception: longueur de ligne incorrecte")
    void testInvalidLineLength() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "12345678\n" + ".........\n".repeat(8);
        assertThrows(IllegalArgumentException.class, () -> {
            new SudokuGrid(9, alphabet, data);
        });
    }

    @Test
    @DisplayName("Test exception: symbole interdit")
    void testInvalidSymbol() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "A........\n" + ".........\n".repeat(8);
        assertThrows(IllegalArgumentException.class, () -> {
            new SudokuGrid(9, alphabet, data);
        });
    }

    @Test
    @DisplayName("Test exception: set sur case non modifiable")
    void testSetOnImmutableCell() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "1........\n" + ".........\n".repeat(8);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertThrows(IllegalStateException.class, () -> {
            grid.set(0, 0, '2');
        });
    }

    @Test
    @DisplayName("Test exception: set avec symbole interdit")
    void testSetWithInvalidSymbol() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = ".........\n".repeat(9);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertThrows(IllegalArgumentException.class, () -> {
            grid.set(0, 0, 'A');
        });
    }

    @Test
    @DisplayName("Test isMutable")
    void testIsMutable() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "1........\n" + ".........\n".repeat(8);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertFalse(grid.isMutable(0, 0));
        assertTrue(grid.isMutable(0, 1));
    }

    @Test
    @DisplayName("Test isComplete avec cellule null")
    void testIsCompleteWithNull() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = ".........\n".repeat(9);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertFalse(grid.isComplete());
    }

    @Test
    @DisplayName("Test isComplete avec valeur invalide")
    void testIsCompleteWithInvalidValue() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = "1........\n" + ".........\n".repeat(8);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        grid.set(0, 1, '1');
        assertFalse(grid.isComplete());
    }

    @Test
    @DisplayName("Test isValidPlacement avec null")
    void testIsValidPlacementWithNull() {
        final Set<Character> alphabet = new HashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            alphabet.add(c);
        }
        final String data = ".........\n".repeat(9);
        final SudokuGrid grid = new SudokuGrid(9, alphabet, data);
        assertTrue(grid.isValidPlacement(0, 0, null));
    }
}

