package mastermind.ihm;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import mastermind.modele.Combinaison;
import mastermind.modele.Partie;

/** Fenêtre du jeu. Composants construits à la main (équivalent d'initComponents). */
public class FenetreJeu extends JFrame {

    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];
    private final boolean demonstration;

    private final JPanel zonePlateau = new JPanel();
    private final JPanel zoneCouleurs = new JPanel();
    private final JPanel zoneBrouillon = new JPanel();
    private final JLabel lblEtat = new JLabel("Essai 1 sur 10");
    private final JLabel lblSecret = new JLabel("Secret : ? ? ? ?");
    private final JButton btnRetirer = new JButton("Retirer le dernier");
    private final JButton btnValider = new JButton("Valider");
    private final JButton btnRejouer = new JButton("Rejouer");
    private final JButton btnAide = new JButton("Aide");

    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Mastermind");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        zonePlateau.setPreferredSize(new Dimension(470, 450));
        zonePlateau.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(zonePlateau, BorderLayout.WEST);

        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        droite.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel infos = new JPanel(new GridLayout(2, 1));
        infos.add(lblEtat);
        infos.add(lblSecret);
        droite.add(infos);
        droite.add(new JLabel("Couleurs", SwingConstants.LEFT));
        zoneCouleurs.setPreferredSize(new Dimension(280, 80));
        zoneCouleurs.setMaximumSize(new Dimension(280, 80));
        droite.add(zoneCouleurs);
        droite.add(new JLabel("Proposition en préparation"));
        zoneBrouillon.setPreferredSize(new Dimension(280, 40));
        zoneBrouillon.setMaximumSize(new Dimension(280, 40));
        droite.add(zoneBrouillon);

        JPanel commandes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        commandes.add(btnRetirer);
        commandes.add(btnValider);
        commandes.add(btnRejouer);
        commandes.add(btnAide);
        droite.add(commandes);
        add(droite, BorderLayout.CENTER);

        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());
        btnAide.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "BP = bien placés : bonne couleur à la bonne position.\n"
                + "MP = mal placés : couleur présente dans le secret, mais à une autre position.\n\n"
                + "Exemple : secret R B R V, proposition B R R R\n"
                + "-> 1 BP (le R en position 3) et 2 MP (le B et un seul des deux autres R).",
                "Aide", JOptionPane.INFORMATION_MESSAGE));
    }

    private void construireComposants() {
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"}) {
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        }
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        zoneCouleurs.setLayout(new GridLayout(2, 3, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length() ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }
        for (JButton bouton : boutonsCouleur) {
            bouton.setEnabled(!fini && brouillon.length() < 4);
        }
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);
        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini) {
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        } else if ("gagnee".equals(partie.getEtat())) {
            lblEtat.setText("Victoire en " + n + " essai(s)");
        } else {
            lblEtat.setText("Perdu en " + n + " essais");
        }
    }

    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) {
            return;
        }
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) {
            return;
        }
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void valider() {
        if (partie.proposer(brouillon.toString())) {
            brouillon.setLength(0);
        }
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }
}
