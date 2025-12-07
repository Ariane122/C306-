package fr.miage.activite2.sudoku;

// Implémentation d'exemple (adapter aux méthodes exactes de l'interface ValeurDeCase du JAR).
// Place-holder pour le corrigé : à compléter une fois la librairie ajoutée.
public class ValeurDeCaseAsChar /* implements ValeurDeCase */ {

    private final char symbole;

    public ValeurDeCaseAsChar(final char symbole) {
        this.symbole = symbole;
    }

    public char getSymbole() {
        return symbole;
    }

    @Override
    public String toString() {
        return String.valueOf(symbole);
    }
}
