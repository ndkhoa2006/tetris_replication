package tetris.ui;

import tetris.util.GameSettings;

import javax.swing.*;
import java.awt.*;

public class GameModeSettingsPanel extends JPanel {
    private final MainWindow window;
    private GameSettings settings;

    private JTextField endlessField;
    private JCheckBox ghostCheck;

    public GameModeSettingsPanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));

        JPanel center = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        center.setOpaque(false);

        JLabel label = new JLabel("Endless base speed (ms, lower = faster):");
        label.setForeground(Color.YELLOW);
        center.add(label, gbc);

        gbc.gridx = 1;
        endlessField = new JTextField(6);
        center.add(endlessField, gbc);

        gbc.gridx = 2;
        JButton slower = new JButton("Slower");
        // slower = increase ms (slower)
        slower.addActionListener(e -> adjustSpeed(+20));
        center.add(slower, gbc);

        gbc.gridx = 3;
        JButton faster = new JButton("Faster");
        // faster = decrease ms (faster)
        faster.addActionListener(e -> adjustSpeed(-20));
        center.add(faster, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        ghostCheck = new JCheckBox("Enable ghost piece");
        ghostCheck.setForeground(Color.YELLOW);
        ghostCheck.setOpaque(false);  
        center.add(ghostCheck, gbc);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        JButton defaults = new JButton("Defaults");
        defaults.setForeground(Color.BLACK);
        defaults.addActionListener(e -> {
            settings = GameSettings.defaultSettings();
            loadFromSettings(settings);
        });
        JButton save = new JButton("Save");
        save.setForeground(Color.BLACK);
        save.addActionListener(e -> {
            try {
                int val = Integer.parseInt(endlessField.getText().trim());
                if (val < 50) val = 50;
                if (val > 1000) val = 1000;
                settings.setEndlessSpeedMs(val);
            } catch (NumberFormatException ex) {
                // ignore and keep previous
            }
            settings.setGhostEnabled(ghostCheck.isSelected());
            window.updateGameSettings(settings);
            JOptionPane.showMessageDialog(this, "Your settings saved successfully", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });
        bottom.add(defaults);
        bottom.add(save);
        add(bottom, BorderLayout.SOUTH);
    }

    private void adjustSpeed(int delta) {
        try {
            int val = Integer.parseInt(endlessField.getText().trim());
            val += delta;
            if (val < 50) val = 50;
            if (val > 1000) val = 1000;
            endlessField.setText(String.valueOf(val));
        } catch (NumberFormatException e) {
            endlessField.setText(String.valueOf(settings.getEndlessSpeedMs()));
        }
    }

    public void loadFromSettings(GameSettings s) {
        this.settings = s;
        endlessField.setText(String.valueOf(s.getEndlessSpeedMs()));
        ghostCheck.setSelected(s.isGhostEnabled());
    }
}
