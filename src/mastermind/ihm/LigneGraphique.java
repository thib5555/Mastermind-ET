package mastermind.ihm;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import mastermind.modele.Essai;

public class LigneGraphique extends JPanel {
    private final PionGraphique[] pions = new PionGraphique[4];
    private final JLabel bp = new JLabel("-", SwingConstants.CENTER);
    private final JLabel mp = new JLabel("-", SwingConstants.CENTER);

    public LigneGraphique(int numero) {
        setLayout(new GridLayout(1, 7, 4, 0));
        add(new JLabel(String.valueOf(numero), SwingConstants.CENTER));
        for (int i = 0; i < pions.length; i++) {
            pions[i] = new PionGraphique();
            add(pions[i]);
        }
        add(bp);
        add(mp);
    }

    public void afficher(Essai essai) {
        for (int i = 0; i < pions.length; i++) {
            String code = essai == null ? "" : essai.getProposition().couleurA(i);
            pions[i].afficher(code);
        }
        bp.setText(essai == null ? "-" : String.valueOf(essai.getResultat().getBienPlaces()));
        mp.setText(essai == null ? "-" : String.valueOf(essai.getResultat().getMalPlaces()));
    }
}
