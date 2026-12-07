package mastermind.ihm;

public class MainGraphique {
    public static void main(String[] args) {
        String a = args.length > 0 ? args[0].replace('\u2013', '-') : "";
        boolean demo = "-demo".equals(a) || "--demo".equals(a);
        javax.swing.SwingUtilities.invokeLater(() -> new FenetreJeu(demo).setVisible(true));
    }
}
