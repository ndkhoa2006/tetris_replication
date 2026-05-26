package tetris;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import tetris.ui.MainWindow;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String name = JOptionPane.showInputDialog(null, "Enter your player name:", "Player Login", JOptionPane.QUESTION_MESSAGE);
            if (name == null || name.isBlank()) {
                name = "Player";
            }
            MainWindow window = new MainWindow(name.trim());
            window.setVisible(true);
        });
    }
}
