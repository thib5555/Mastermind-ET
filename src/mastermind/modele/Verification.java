package mastermind.modele;

import java.util.Random;

/** Vérifications des jalons 1 à 4 (lancer avec Run File). */
public class Verification {

    private static int echecs = 0;

    private static void attendu(String nom, Object obtenu, Object voulu) {
        boolean ok = String.valueOf(obtenu).equals(String.valueOf(voulu));
        if (!ok) {
            echecs++;
        }
        System.out.println((ok ? "OK...    " : "ECHEC ") + nom + " -> " + obtenu
                + (ok ? "" : "  (attendu " + voulu + ")"));
    }

    public static void main(String[] args) {
        // Jalon 1
        String c = Combinaison.COULEURS;
        attendu("COULEURS", "" + c.charAt(0) + c.charAt(5) + c.indexOf('B') + c.indexOf('M') + c.indexOf('X'),
                "RM15-1");
        attendu("valide 'r b r v'", Combinaison.estValide("r b r v"), true);
        attendu("valide RRRR", Combinaison.estValide("RRRR"), true);
        attendu("valide RBR", Combinaison.estValide("RBR"), false);
        attendu("valide RBRVX", Combinaison.estValide("RBRVX"), false);
        attendu("valide 'R ?RV'", Combinaison.estValide("R ?RV"), false);
        attendu("valide ''", Combinaison.estValide(""), false);
        attendu("valide null", Combinaison.estValide(null), false);
        Combinaison k = new Combinaison(Combinaison.normaliser("r b r v"));
        attendu("positions", k.couleurA(0) + k.couleurA(1) + k.couleurA(2) + k.couleurA(3), "RBRV");
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        attendu("tirage reproductible", t1.getCode().equals(t2.getCode()) + "/" + Combinaison.estValide(t1.getCode()),
                "true/true");

        // Jalon 2 : série de régression
        String[][] serie = {
            {"RBRV", "RBRV", "4", "0"}, {"RBRV", "JJOO", "0", "0"}, {"RBRV", "RRRR", "2", "0"},
            {"RBRV", "BRRR", "1", "2"}, {"RBRV", "BRVR", "0", "4"}, {"RBVJ", "BBOO", "1", "0"},
            {"RRBB", "BBRR", "0", "4"}, {"RRRR", "RBBB", "1", "0"}, {"RBVJ", "RBVM", "3", "0"},
            {"RBVJ", "OBOO", "1", "0"}
        };
        for (String[] l : serie) {
            Resultat r = Evaluateur.evaluer(new Combinaison(l[0]), new Combinaison(l[1]));
            attendu(l[0] + " / " + l[1], r.getBienPlaces() + "," + r.getMalPlaces(), l[2] + "," + l[3]);
        }
        Combinaison s = new Combinaison("RBRV");
        StringBuilder sb = new StringBuilder();
        for (String p : new String[]{"BRRR", "JJOO", "BRRR"}) {
            Resultat r = Evaluateur.evaluer(s, new Combinaison(p));
            sb.append("(").append(r.getBienPlaces()).append(",").append(r.getMalPlaces()).append(")");
        }
        attendu("enchainement", sb, "(1,2)(0,0)(1,2)");

        // Jalon 4
        Partie p = new Partie(new Combinaison("RBRV"));
        attendu("secret masque", p.getSecretRevele(), "? ? ? ?");
        boolean a = p.proposer("XYZ");
        attendu("XYZ", a + "/" + p.getNombreEssais(), "false/0");
        boolean b = p.proposer("b r r r");
        Resultat r0 = p.getEssai(0).getResultat();
        attendu("b r r r", b + "/" + p.getNombreEssais() + "/" + p.getEssai(0).getProposition().getCode()
                + "/" + r0.getBienPlaces() + "/" + r0.getMalPlaces(), "true/1/BRRR/1/2");

        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            g.proposer("JJOO");
        }
        g.proposer("RBRV");
        boolean extra = g.proposer("JJOO");
        attendu("gagner au 10e", g.getEtat() + "/" + g.getNombreEssais() + "/" + g.getSecretRevele() + "/" + extra,
                "gagnee/10/RBRV/false");

        Partie d = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            d.proposer("JJOO");
        }
        attendu("perdre", d.getEtat() + "/" + d.getNombreEssais() + "/" + d.getSecretRevele() + "/"
                + d.getEssai(0).getProposition().getCode() + d.getEssai(9).getResultat().getBienPlaces(),
                "perdue/10/RBRV/JJOO0");

        System.out.println(echecs == 0 ? "\nTOUT EST OK" : "\n" + echecs + " ECHEC(S)");
    }
}
