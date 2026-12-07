package mastermind.modele;

public class Evaluateur {

    private Evaluateur() {
    }

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[Combinaison.COULEURS.length()];
        int[] resteProposition = new int[Combinaison.COULEURS.length()];

        // Premier passage : positions exactes
        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }
        // Second passage : minimum par couleur
        for (int c = 0; c < resteSecret.length; c++) {
            malPlaces += Math.min(resteSecret[c], resteProposition[c]);
        }
        return new Resultat(bienPlaces, malPlaces);
    }
}
