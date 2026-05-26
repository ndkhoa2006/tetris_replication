package tetris.ui;

import javax.swing.*;
import java.awt.*;

public class RulesPanel extends JPanel {
    private final MainWindow window;
    private final JTextArea textArea;

    public RulesPanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));     // panel purple

        TetrisTitle title = new TetrisTitle();
        add(title, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(60, 0, 120));  // area purple
        textArea.setForeground(Color.YELLOW);           // text yellow

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(60, 0, 120));
        scroll.setOpaque(false);

        add(scroll, BorderLayout.CENTER);

        JButton back = new JButton("Back to menu");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(back);
        back.addActionListener(e -> window.showMenu());
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    private static final String RULES_TEXT = """
        Tetris Rules

        - Blocks (tetrominoes) fall from the top. Arrange them to form full horizontal lines.
        - Full lines are cleared; blocks above fall down.
        - If the stack reaches the top, the game is over.

        Controls (default):
        - Move Left: A
        - Move Right: D
        - Soft Drop: S
        - Rotate Right: W
        - Hard Drop: Space
        - Hold / Swap: C
        - Pause: P

        Scoring:
        - 1 line: 100 points
        - 2 lines: 300 points
        - 3 lines: 500 points
        - 4 lines (Tetris): 800 points
        - Both Endless and Time modes use a time-based multiplier that increases every 30 seconds.

        Game modes:
        - Endless: speed is fixed according to your settings; you play until the board fills.
        - Time: starts at 600ms, speeds up by 25ms every 30s down to 50ms, with a 10-minute time limit.
        - Level increases by 1 every 30s in both modes.
        - Ghost piece (outline of landing position) can be toggled in Game Mode settings.
        """;
    public void refresh() {
        textArea.setText(RULES_TEXT);
        textArea.setCaretPosition(0);
    }
}
