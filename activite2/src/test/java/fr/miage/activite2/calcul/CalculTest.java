package fr.miage.activite2.calcul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculTest {

    @Test
    @DisplayName("Le constructeur privé est couvert via réflexion")
    void testConstructeurPrive() throws Exception {
        var ctor = Calcul.class.getDeclaredConstructor();
        ctor.setAccessible(true);
        Object instance = ctor.newInstance();
    }

    @Test
    void testSomme() {
        assertEquals(5, Calcul.somme(2, 3));
        assertEquals(-1, Calcul.somme(2, -3));
        assertEquals(0, Calcul.somme(0, 0));
    }

    @Test
    void testNoteBornee_BelowMin() {
        assertEquals(0.0, Calcul.noteBornee(-2.0, 0.0, 20.0));
    }

    @Test
    void testNoteBornee_AboveMax() {
        assertEquals(20.0, Calcul.noteBornee(25.0, 0.0, 20.0));
    }

    @Test
    void testNoteBornee_Inside() {
        assertEquals(12.5, Calcul.noteBornee(12.5, 0.0, 20.0));
    }

    @Test
    void testNoteBornee_MinGreaterThanMax() {
        assertThrows(IllegalArgumentException.class, () -> Calcul.noteBornee(10.0, 5.0, 3.0));
    }

    @Test
    void testDivision() {
        assertEquals(4, Calcul.division(8, 2));
        assertEquals(-4, Calcul.division(-8, 2));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Calcul.division(8, 0));
    }
}
