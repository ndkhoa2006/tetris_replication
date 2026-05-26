package tetris.ui;

import tetris.leaderboard.Leaderboard;
import tetris.leaderboard.LeaderboardEntry;
import tetris.logic.GameController;
import tetris.logic.GameListener;
import tetris.model.*;
import tetris.model.TetrominoShapes;
import tetris.util.GameSettings;
import tetris.util.InputConfig;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class SinglePlayerPanel extends JPanel implements GameListener {
    private final MainWindow window;
    private final Leaderboard leaderboard;

    private GameController controller;
    private Board board;
    private GameMode mode;

    private final Color[] colors = {
            new Color(0, 255, 255),
            new Color(255, 255, 0),
            new Color(128, 0, 128),
            new Color(0, 255, 0),
            new Color(255, 0, 0),
            new Color(0, 0, 255),
            new Color(255, 165, 0)
    };

    public SinglePlayerPanel(MainWindow window, Leaderboard leaderboard) {
        this.window = window;
        this.leaderboard = leaderboard;
        setBackground(new Color(60, 0, 120));
        setFocusable(true);
        applyInputConfig();
    }

    public void applyInputConfig() {
        InputConfig cfg = window.getInputConfig();
        int cond = JComponent.WHEN_IN_FOCUSED_WINDOW;
        InputMap im = getInputMap(cond);
        ActionMap am = getActionMap();
        im.clear();
        am.clear();

        im.put(KeyStroke.getKeyStroke(cfg.getLeft(), 0), "left");
        im.put(KeyStroke.getKeyStroke(cfg.getRight(), 0), "right");
        im.put(KeyStroke.getKeyStroke(cfg.getSoftDrop(), 0), "down");
        im.put(KeyStroke.getKeyStroke(cfg.getRotateRight(), 0), "rotate");
        im.put(KeyStroke.getKeyStroke(cfg.getHardDrop(), 0), "hardDrop");
        im.put(KeyStroke.getKeyStroke(cfg.getHold(), 0), "hold");
        im.put(KeyStroke.getKeyStroke(cfg.getPause(), 0), "pause");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "menu");

        am.put("left", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.moveLeft(); repaint(); }
            }
        });
        am.put("right", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.moveRight(); repaint(); }
            }
        });
        am.put("down", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.softDrop(); repaint(); }
            }
        });
        am.put("rotate", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.rotateRight(); repaint(); }
            }
        });
        am.put("hardDrop", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.hardDrop(); repaint(); }
            }
        });
        am.put("hold", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.holdOrSwap(); repaint(); }
            }
        });
        am.put("pause", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (controller != null) { controller.togglePause(); repaint(); }
            }
        });
        am.put("menu", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                window.showMenu();
            }
        });
    }

    public void startNewGame(GameMode mode) {
        this.mode = mode;
        board = new Board(20, 10);
        GameSettings settings = window.getGameSettings();
        controller = new GameController(board, mode, settings, this);
        requestFocusInWindow();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (board == null || controller == null) return;

        int cell = 30;
        int boardWidth = board.getCols() * cell;
        int boardHeight = board.getRows() * cell;

        int offsetX = (getWidth() - boardWidth) / 2;
        int offsetY = 80;

        // Draw title at top
        Graphics2D g2 = (Graphics2D) g.create();
        TetrisTitle title = new TetrisTitle();
        title.setSize(getWidth(), 60);
        title.paint(g2);
        g2.dispose();

        // side panels for next and hold
        drawNextPreview(g, offsetX - 120, offsetY + 40);
        drawHoldPreview(g, offsetX + boardWidth + 40, offsetY + 40);

        g.setColor(Color.DARK_GRAY);
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                g.drawRect(offsetX + c * cell, offsetY + r * cell, cell, cell);
            }
        }

        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                int val = board.getCell(r, c);
                if (val >= 0) {
                    g.setColor(colors[val % colors.length]);
                    g.fillRect(offsetX + c * cell + 1, offsetY + r * cell + 1, cell - 2, cell - 2);
                }
            }
        }

        if (window.getGameSettings().isGhostEnabled()) {
            drawGhostPiece(g, offsetX, offsetY, cell);
        }

        Tetromino current = controller.getCurrentTetromino();
        if (current != null) {
            int[][] shape = current.getShape();
            g.setColor(colors[current.getType().ordinal() % colors.length]);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (shape[r][c] == 0) continue;
                    int br = current.getY() + r;
                    int bc = current.getX() + c;
                    if (br < 0) continue;
                    g.fillRect(offsetX + bc * cell + 1, offsetY + br * cell + 1, cell - 2, cell - 2);
                }
            }
        }

        g.setColor(Color.YELLOW);
        g.drawString("Player: " + window.getPlayerName(), 20, 80);
        g.drawString("Mode: " + mode, 20, 100);
        g.drawString("Score: " + controller.getScore(), 20, 120);
        g.drawString("Level: " + controller.getLevel(), 20, 140);
        g.drawString("Lines: " + controller.getTotalLinesCleared(), 20, 160);

        int elapsed = controller.getSecondsElapsed();
        g.drawString("Time: " + elapsed + "s", 20, 180);

        if (controller.isPaused()) {
            g.setColor(Color.YELLOW);
            g.drawString("PAUSED", getWidth() / 2 - 20, 70);
        }

        if (controller.isGameOver()) {
            g.setColor(Color.YELLOW);
            g.drawString("GAME OVER - Press ESC to menu", getWidth() / 2 - 120, 70);
        }
    }

    private void drawGhostPiece(Graphics g, int offsetX, int offsetY, int cell) {
        Tetromino current = controller.getCurrentTetromino();
        if (current == null) return;
        Tetromino ghost = new Tetromino(current.getType(), current.getX(), current.getY());
        ghost.setRotation(current.getRotation());
        int gy = ghost.getY();
        while (board.canPlace(ghost, ghost.getX(), gy + 1)) {
            gy++;
        }
        ghost.setY(gy);
        int[][] shape = ghost.getShape();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(255, 255, 255, 80));
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (shape[r][c] == 0) continue;
                int br = ghost.getY() + r;
                int bc = ghost.getX() + c;
                if (br < 0) continue;
                g2.fillRect(offsetX + bc * cell + 1, offsetY + br * cell + 1, cell - 2, cell - 2);
            }
        }
        g2.dispose();
    }

    private void drawNextPreview(Graphics g, int x, int y) {
        g.setColor(Color.YELLOW);
        g.drawString("NEXT", x + 10, y - 10);
        g.drawRect(x, y, 80, 80);
        Tetromino next = controller.getNextTetromino();
        if (next == null) return;
        int cell = 16;
        int[][] shape = TetrominoShapes.getShape(next.getType(), 0);
        g.setColor(colors[next.getType().ordinal() % colors.length]);
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (shape[r][c] == 0) continue;
                int px = x + 10 + c * cell;
                int py = y + 10 + r * cell;
                g.fillRect(px, py, cell - 2, cell - 2);
            }
        }
    }

    private void drawHoldPreview(Graphics g, int x, int y) {
        g.setColor(Color.YELLOW);
        g.drawString("HOLD", x + 10, y - 10);
        g.drawRect(x, y, 80, 80);
        Tetromino hold = controller.getHoldTetromino();
        if (hold == null) return;
        int cell = 16;
        int[][] shape = TetrominoShapes.getShape(hold.getType(), 0);
        g.setColor(colors[hold.getType().ordinal() % colors.length]);
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (shape[r][c] == 0) continue;
                int px = x + 10 + c * cell;
                int py = y + 10 + r * cell;
                g.fillRect(px, py, cell - 2, cell - 2);
            }
        }
    }

    @Override
    public void onGameUpdated() { repaint(); }

    @Override
    public void onGameOver(GameController source) {
        if (source != controller) return;
        repaint();
        String name = window.getPlayerName();
        int time = controller.getSecondsElapsed();
        int speed = (controller.getMode() == GameMode.SINGLE_ENDLESS)
                ? window.getGameSettings().getEndlessSpeedMs() : 0;
        LeaderboardEntry entry = new LeaderboardEntry(name, controller.getScore(), controller.getMode(), time, speed);
        leaderboard.addEntry(entry);
        window.saveLeaderboard();
    }
}
