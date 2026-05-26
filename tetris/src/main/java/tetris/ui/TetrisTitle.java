package tetris.ui;

import javax.swing.*;
import java.awt.*;

public class TetrisTitle extends JComponent {
    private static final String TEXT = "TETRIS";
    private static final Color[] COLORS = {
            new Color(0, 255, 255),   // I
            new Color(255, 255, 0),   // O
            new Color(128, 0, 128),   // T
            new Color(0, 255, 0),     // S
            new Color(255, 0, 0),     // Z
            new Color(0, 0, 255)      // J
    };

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(400, 80);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 48);
        g2.setFont(font);

        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(TEXT);
        int x = (getWidth() - textWidth) / 2;
        int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;

        for (int i = 0; i < TEXT.length(); i++) {
            char ch = TEXT.charAt(i);
            g2.setColor(COLORS[i % COLORS.length]);
            String s = String.valueOf(ch);
            g2.drawString(s, x, y);
            x += fm.charWidth(ch);
        }
        g2.dispose();
    }
}
