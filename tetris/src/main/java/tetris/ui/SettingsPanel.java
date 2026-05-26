package tetris.ui;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {
    private final MainWindow window;
    private final KeybindSettingsPanel keyPanel;
    private final GameModeSettingsPanel modePanel;
    private final CardLayout cardLayout;
    private final JPanel cards;

    public SettingsPanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));

        TetrisTitle title = new TetrisTitle();
        add(title, BorderLayout.NORTH);

        keyPanel = new KeybindSettingsPanel(window);
        modePanel = new GameModeSettingsPanel(window);

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);
        cards.add(keyPanel, "keys");
        cards.add(modePanel, "modes");

        add(cards, BorderLayout.CENTER);

        JPanel topButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topButtons.setOpaque(false);
        JButton keyBtn = new JButton("Keybinds");
        keyBtn.setForeground(Color.BLACK);
        keyBtn.addActionListener(e -> showKeybinds());
        JButton modeBtn = new JButton("Game Modes");
        modeBtn.setForeground(Color.BLACK);
        modeBtn.addActionListener(e -> showModes());
        JButton back = new JButton("Back to menu");
        back.setForeground(Color.BLACK);
        back.addActionListener(e -> window.showMenu());
        topButtons.add(keyBtn);
        topButtons.add(modeBtn);
        topButtons.add(back);
        add(topButtons, BorderLayout.SOUTH);
    }

    public void showKeybinds() {
        keyPanel.loadFromConfig(window.getInputConfig());
        cardLayout.show(cards, "keys");
    }

    public void showModes() {
        modePanel.loadFromSettings(window.getGameSettings());
        cardLayout.show(cards, "modes");
    }
}
