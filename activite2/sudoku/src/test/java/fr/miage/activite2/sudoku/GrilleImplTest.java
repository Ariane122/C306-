package fr.miage.activite2.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Tests d'exemple (adapter lorsque les interfaces du JAR sont disponibles).
class GrilleImplTest {

    @Test
    void tailleEtValeurs() {
        GrilleImpl g = new GrilleImpl();
        assertEquals(9, g.getDimension());
        assertTrue(g.getValeursAutorisees().contains('5'));
    }

    @Test
    void setEtGet() {
        GrilleImpl g = new GrilleImpl();
        g.setValeur(0, 0, '1');
        assertEquals(Character.valueOf('1'), g.getValeur(0, 0));
    }

    @Test
    void conflitLigneColonneBloc() {
        GrilleImpl g = new GrilleImpl();
        g.setValeur(0, 0, '2');
        assertThrows(IllegalStateException.class, () -> g.setValeur(0, 1, '2'));
        assertThrows(IllegalStateException.class, () -> g.setValeur(1, 0, '2'));
        assertThrows(IllegalStateException.class, () -> g.setValeur(1, 1, '2')); // même bloc
    }

    @Test
    void valeurInterdite() {
        GrilleImpl g = new GrilleImpl();
        assertThrows(IllegalArgumentException.class, () -> g.setValeur(0, 0, 'X'));
        assertThrows(IllegalArgumentException.class, () -> g.setValeur(0, 0, null));
    }
}
