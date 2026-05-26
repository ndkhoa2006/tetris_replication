package tetris.ui;

import tetris.util.InputConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeybindSettingsPanel extends JPanel {
    private final MainWindow window;
    private InputConfig config;

    private JButton leftBtn;
    private JButton rightBtn;
    private JButton softDropBtn;
    private JButton rotateBtn;
    private JButton hardDropBtn;
    private JButton holdBtn;
    private JButton pauseBtn;

    public KeybindSettingsPanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));

        JPanel center = new JPanel(new GridLayout(0, 3, 15, 10));
        center.setAlignmentX(CENTER_ALIGNMENT);
        center.setOpaque(false);
        

        leftBtn = new JButton();
        rightBtn = new JButton();
        softDropBtn = new JButton();
        rotateBtn = new JButton();
        hardDropBtn = new JButton();
        holdBtn = new JButton();
        pauseBtn = new JButton();

        addRow(center, "Move Left", leftBtn, () -> captureKey(code -> config.setLeft(code)));
        addRow(center, "Move Right", rightBtn, () -> captureKey(code -> config.setRight(code)));
        addRow(center, "Soft Drop", softDropBtn, () -> captureKey(code -> config.setSoftDrop(code)));
        addRow(center, "Rotate Right", rotateBtn, () -> captureKey(code -> config.setRotateRight(code)));
        addRow(center, "Hard Drop", hardDropBtn, () -> captureKey(code -> config.setHardDrop(code)));
        addRow(center, "Hold", holdBtn, () -> captureKey(code -> config.setHold(code)));
        addRow(center, "Pause", pauseBtn, () -> captureKey(code -> config.setPause(code)));

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        JButton defaults = new JButton("Defaults");
        defaults.setForeground(Color.BLACK);
        defaults.addActionListener(e -> {
            config = InputConfig.defaultConfig();
            loadFromConfig(config);
        });
        JButton save = new JButton("Save");
        save.setForeground(Color.BLACK);
        save.addActionListener(e -> {
            window.updateInputConfig(config);
            JOptionPane.showMessageDialog(this, "Your settings saved successfully", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });
        bottom.add(defaults);
        bottom.add(save);
        add(bottom, BorderLayout.SOUTH);
    }

    private interface KeyConsumer { void accept(int keyCode); }

    private void addRow(JPanel panel, String label, JButton button, Runnable onChange) {
       JLabel l = new JLabel(label);
        l.setForeground(Color.YELLOW);
        l.setHorizontalAlignment(SwingConstants.CENTER); 
        panel.add(l);
        button.setForeground(Color.BLACK);
        panel.add(button);
        JButton changeBtn = new JButton("Change");
        changeBtn.setForeground(Color.BLACK);
        changeBtn.setPreferredSize(new Dimension(90, 30));
        changeBtn.addActionListener(e -> onChange.run());
        panel.add(changeBtn);
    }

    public void loadFromConfig(InputConfig cfg) {
        this.config = cfg;
        leftBtn.setText(InputConfig.keyText(cfg.getLeft()));
        rightBtn.setText(InputConfig.keyText(cfg.getRight()));
        softDropBtn.setText(InputConfig.keyText(cfg.getSoftDrop()));
        rotateBtn.setText(InputConfig.keyText(cfg.getRotateRight()));
        hardDropBtn.setText(InputConfig.keyText(cfg.getHardDrop()));
        holdBtn.setText(InputConfig.keyText(cfg.getHold()));
        pauseBtn.setText(InputConfig.keyText(cfg.getPause()));
    }

    private void captureKey(KeyConsumer consumer) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Press a key", true);
        JLabel label = new JLabel("Press a key...", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(200, 80));
        dialog.add(label);
        dialog.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                consumer.accept(e.getKeyCode());
                dialog.dispose();
                loadFromConfig(config);
            }
        });
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                dialog.requestFocusInWindow();
            }
        });
        dialog.setVisible(true);
    }
}
