package mastermind.modele;

import java.util.ArrayList;

public class Partie {
    public static final int MAX_ESSAIS = 10;

    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();
        this.etat = "en cours";
    }

    public boolean proposer(String saisie) {
        if (estTerminee() || !Combinaison.estValide(saisie)) {
            return false;
        }
        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));
        Resultat resultat = Evaluateur.evaluer(secret, proposition);
        essais.add(new Essai(proposition, resultat));
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        } else if (getNombreEssais() >= MAX_ESSAIS) {
            etat = "perdue";
        }
        return true;
    }

    public int getNombreEssais() {
        return essais.size();
    }

    public Essai getEssai(int i) {
        return essais.get(i);
    }

    public String getEtat() {
        return etat;
    }

    public boolean estTerminee() {
        return "gagnee".equals(etat) || "perdue".equals(etat);
    }

    public String getSecretRevele() {
        return estTerminee() ? secret.getCode() : "? ? ? ?";
    }
}
