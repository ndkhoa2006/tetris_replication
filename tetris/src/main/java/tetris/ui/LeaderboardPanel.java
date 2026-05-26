package tetris.ui;

import tetris.leaderboard.Leaderboard;
import tetris.leaderboard.LeaderboardEntry;
import tetris.model.GameMode;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class LeaderboardPanel extends JPanel {
    private final MainWindow window;
    private final Leaderboard leaderboard;

    private final JTable table;
    private final JComboBox<GameMode> modeBox;

    public LeaderboardPanel(MainWindow window, Leaderboard leaderboard) {
        this.window = window;
        this.leaderboard = leaderboard;

        setLayout(new BorderLayout());
        setBackground(new Color(60, 0, 120));

        TetrisTitle title = new TetrisTitle();
        add(title, BorderLayout.NORTH);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);
        JLabel modeLabel = new JLabel("Mode:");
        modeLabel.setForeground(Color.YELLOW);
        top.add(modeLabel);

        modeBox = new JComboBox<>(new GameMode[]{GameMode.SINGLE_ENDLESS, GameMode.SINGLE_TIME});
        modeBox.addActionListener(e -> refresh());
        modeBox.setForeground(Color.BLACK);
        top.add(modeBox);

        JButton back = new JButton("Back to menu");
        back.setForeground(Color.BLACK);
        back.addActionListener(e -> window.showMenu());
        top.add(back);

        add(top, BorderLayout.SOUTH);

        

        table = new JTable();
        table.setForeground(Color.YELLOW);
        table.setBackground(new Color(177, 156, 217));
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);  
        scroll.getViewport().setBackground(new Color(60, 0, 120)); 
        scroll.setOpaque(false); 

        add(scroll, BorderLayout.CENTER);

        refresh();
    }

    public void refresh() {
        GameMode mode = (GameMode) modeBox.getSelectedItem();
        if (mode == null) mode = GameMode.SINGLE_ENDLESS;
        List<LeaderboardEntry> entries = leaderboard.getEntries(mode);

        DefaultTableModel model;
        if (mode == GameMode.SINGLE_TIME) {
            String[] cols = {"Rank", "Name", "Score", "Best Time (s)", "Date"};
            model = new DefaultTableModel(cols, 0) {
                @Override public boolean isCellEditable(int r, int c) { return false; }
            };
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            int rank = 1;
            for (LeaderboardEntry e : entries) {
                model.addRow(new Object[]{rank++, e.getPlayerName(), e.getScore(), e.getTimeSeconds(), e.getDateTime().format(fmt)});
            }
        } else {
            String[] cols = {"Rank", "Name", "Score", "Best Time (s)", "Speed (ms)", "Date"};
            model = new DefaultTableModel(cols, 0) {
                @Override public boolean isCellEditable(int r, int c) { return false; }
            };
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            int rank = 1;
            for (LeaderboardEntry e : entries) {
                model.addRow(new Object[]{rank++, e.getPlayerName(), e.getScore(), e.getTimeSeconds(), e.getSpeedMs(), e.getDateTime().format(fmt)});
            }
        }
        table.setModel(model);
    }
}
