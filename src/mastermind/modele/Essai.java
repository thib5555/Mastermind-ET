package mastermind.modele;

public class Essai {
    private final Combinaison proposition;
    private final Resultat resultat;

    public Essai(Combinaison proposition, Resultat resultat) {
        this.proposition = proposition;
        this.resultat = resultat;
    }

    public Combinaison getProposition() {
        return proposition;
    }

    public Resultat getResultat() {
        return resultat;
    }
}
