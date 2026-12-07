package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

    static void afficherLigne(int numero, Essai essai) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%5d   ", numero));
        for (int i = 0; i < 4; i++) {
            sb.append(essai == null ? "." : essai.getProposition().couleurA(i)).append(' ');
        }
        sb.append(String.format("  %2s  %2s",
                essai == null ? "-" : String.valueOf(essai.getResultat().getBienPlaces()),
                essai == null ? "-" : String.valueOf(essai.getResultat().getMalPlaces())));
        System.out.println(sb);
    }

    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai   Proposition   BP  MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    private static boolean estDemo(String[] args) {
        if (args.length == 0) {
            return false;
        }
        String a = args[0].replace('\u2013', '-');
        return "-demo".equals(a) || "--demo".equals(a);
    }

    public static void main(String[] args) {
        Combinaison secret = estDemo(args) ? new Combinaison("RBRV") : Combinaison.tirer(new Random());
        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilises : " + partie.getNombreEssais() + " sur " + Partie.MAX_ESSAIS);
            if (partie.estTerminee()) {
                if ("gagnee".equals(partie.getEtat())) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : les " + Partie.MAX_ESSAIS + " essais sont utilises.");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }
            System.out.println("Couleurs : R (rouge), B (bleu), V (vert), J (jaune), O (orange), M (mauve)");
            System.out.print("Entrez quatre couleurs : ");
            if (!clavier.hasNextLine()) {
                System.out.println("\nEntree fermee, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
    }
}
