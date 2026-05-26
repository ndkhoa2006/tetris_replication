package tetris.ui;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(MainWindow window) {
        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));

        TetrisTitle title = new TetrisTitle();
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JButton singleEndless = createButton("Single Player - Endless");
        singleEndless.addActionListener(e -> window.startSingleEndless());
        gbc.gridy = 0;
        center.add(singleEndless, gbc);

        JButton singleTime = createButton("Single Player - Time");
        singleTime.addActionListener(e -> window.startSingleTime());
        gbc.gridy = 1;
        center.add(singleTime, gbc);

        JButton leaderboard = createButton("Leaderboards");
        leaderboard.addActionListener(e -> window.showLeaderboard());
        gbc.gridy = 2;
        center.add(leaderboard, gbc);

        JButton rules = createButton("Rules");
        rules.addActionListener(e -> window.showRules());
        gbc.gridy = 3;
        center.add(rules, gbc);

        JButton settings = createButton("Settings");
        settings.addActionListener(e -> window.showSettings());
        gbc.gridy = 4;
        center.add(settings, gbc);

        JButton exit = createButton("Exit");
        exit.addActionListener(e -> System.exit(0));
        gbc.gridy = 5;
        center.add(exit, gbc);

        add(center, BorderLayout.CENTER);
    }

    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setForeground(Color.BLACK);
        return b;
    }
}
