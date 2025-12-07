package fr.miage.activite2.calcul;

/**
 * Classe utilitaire de calculs simples.
 * Conçue pour passer Checkstyle, PMD et SpotBugs.
 */
public final class Calcul {

    /** Constructeur privé pour classe utilitaire. */
    private Calcul() { }

    /**
     * Additionne deux entiers.
     *
     * @param a premier opérande
     * @param b second opérande
     * @return la somme a + b
     */
    public static int somme(final int a, final int b) {
        return a + b;
    }

    /**
     * Retourne la note bornée dans l'intervalle [min, max].
     * <ul>
     *     <li>Si note &gt;= max, retourne max</li>
     *     <li>Si note &lt;= min, retourne min</li>
     *     <li>Sinon, retourne note</li>
     * </ul>
     *
     * @param note valeur de la note
     * @param min borne inférieure incluse
     * @param max borne supérieure incluse
     * @return la note bornée
     * @throws IllegalArgumentException si min &gt; max
     */
    public static double noteBornee(
            final double note, final double min, final double max) {
        if (min > max) {
            throw new IllegalArgumentException("min doit être <= max");
        }
        if (note >= max) {
            return max;
        }
        if (note <= min) {
            return min;
        }
        return note;
    }

    /**
     * Réalise la division entière a / b.
     *
     * @param a dividende
     * @param b diviseur (non nul)
     * @return a / b
     * @throws IllegalArgumentException si b == 0
     */
    public static int division(final int a, final int b) {
        if (b == 0) {
            throw new IllegalArgumentException("b ne doit pas etre 0");
        }
        return a / b;
    }
}
