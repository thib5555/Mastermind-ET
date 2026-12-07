package mastermind.ihm;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class PionGraphique extends JLabel {

    public PionGraphique() {
        super("", SwingConstants.CENTER);
        setOpaque(true);
        setPreferredSize(new Dimension(42, 30));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        afficher("");
    }

    public static Color fond(String code) {
        switch (code) {
            case "R": return new Color(159, 55, 68);
            case "B": return new Color(40, 86, 139);
            case "V": return new Color(40, 113, 89);
            case "J": return new Color(255, 219, 114);
            case "O": return new Color(255, 192, 138);
            case "M": return new Color(114, 78, 135);
            default: return Color.WHITE;
        }
    }

    public static Color encre(String code) {
        return code.isEmpty() || "J".equals(code) || "O".equals(code) ? Color.BLACK : Color.WHITE;
    }

    public void afficher(String code) {
        setText(code.isEmpty() ? "." : code);
        setForeground(encre(code));
        setBackground(fond(code));
    }
}
