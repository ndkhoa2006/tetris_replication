package tetris.logic;

import tetris.model.*;
import tetris.util.GameSettings;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController implements ActionListener {
    private final Board board;
    private Tetromino current;
    private Tetromino next;
    private Tetromino hold;
    private boolean hasHeldThisTurn;

    private final Timer timer;
    private final GameMode mode;
    private final GameSettings settings;
    private final ScoringStrategy scoring;
    private final GameListener listener;

    private int score;
    private int level;
    private int totalLinesCleared;
    private boolean gameOver;
    private boolean paused;
    private final long startTimeMillis;

    public GameController(Board board, GameMode mode, GameSettings settings, GameListener listener) {
        this.board = board;
        this.mode = mode;
        this.settings = settings;
        this.scoring = new ClassicScoring();
        this.listener = listener;
        int delay = (mode == GameMode.SINGLE_ENDLESS) ? settings.getEndlessSpeedMs() : settings.getTimeBaseSpeedMs();
        this.timer = new Timer(delay, this);
        spawnInitialPieces();
        this.startTimeMillis = System.currentTimeMillis();
        this.timer.start();
    }

    private int spawnX() { return board.getCols() / 2 - 2; }

    private void spawnInitialPieces() {
        current = TetrominoFactory.randomTetromino(board.getCols());
        next = TetrominoFactory.randomTetromino(board.getCols());
        hold = null;
        hasHeldThisTurn = false;
        if (!board.canPlace(current, current.getX(), current.getY())) {
            gameOver = true;
            timer.stop();
        }
    }

    private void spawnNextPiece() {
        current = next;
        current.setX(spawnX());
        current.setY(0);
        next = TetrominoFactory.randomTetromino(board.getCols());
        hasHeldThisTurn = false;
        if (!board.canPlace(current, current.getX(), current.getY())) {
            gameOver = true;
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        tick();
        if (listener != null) listener.onGameUpdated();
    }

    public void tick() {
        if (gameOver || paused) return;

        int elapsed = getSecondsElapsed();
        if (mode == GameMode.SINGLE_TIME) {
            // time limit
            if (elapsed >= settings.getTimeDurationSeconds()) {
                gameOver = true;
                timer.stop();
                if (listener != null) listener.onGameOver(this);
                return;
            }
            // speed up every 30s
            int steps = elapsed / 30;
            int delay = settings.getTimeBaseSpeedMs() - steps * settings.getTimeSpeedStepMs();
            if (delay < settings.getTimeMinSpeedMs()) delay = settings.getTimeMinSpeedMs();
            if (delay != timer.getDelay()) timer.setDelay(delay);
        }

        // level increases every 30s in both modes
        int newLevel = elapsed / 30;
        if (newLevel > level) level = newLevel;

        moveDownInternal();
    }

    private void moveDownInternal() {
        if (board.canPlace(current, current.getX(), current.getY() + 1)) {
            current.setY(current.getY() + 1);
        } else {
            lockAndClear();
        }
    }

    private void lockAndClear() {
        board.lockTetromino(current);
        int lines = board.clearFullLines();
        if (lines > 0) {
            int base = scoring.computeBasePoints(lines);
            int elapsed = getSecondsElapsed();
            int steps = elapsed / 30;
            double multiplier = 1.0 + 0.25 * steps; // used in both modes
            score += (int) Math.round(base * multiplier);
            totalLinesCleared += lines;
        }
        spawnNextPiece();
        if (gameOver && listener != null) listener.onGameOver(this);
    }

    public void moveLeft() {
        if (gameOver || paused) return;
        if (board.canPlace(current, current.getX() - 1, current.getY())) {
            current.setX(current.getX() - 1);
        }
    }

    public void moveRight() {
        if (gameOver || paused) return;
        if (board.canPlace(current, current.getX() + 1, current.getY())) {
            current.setX(current.getX() + 1);
        }
    }

    public void softDrop() {
        if (gameOver || paused) return;
        moveDownInternal();
    }

    public void hardDrop() {
        if (gameOver || paused) return;
        while (board.canPlace(current, current.getX(), current.getY() + 1)) {
            current.setY(current.getY() + 1);
        }
        lockAndClear();
        if (listener != null) listener.onGameUpdated();
    }

    public void rotateRight() {
        if (gameOver || paused) return;
        int oldRot = current.getRotation();
        current.rotateClockwise();
        if (!board.canPlace(current, current.getX(), current.getY())) {
            current.setRotation(oldRot);
        }
    }

    public void holdOrSwap() {
        if (gameOver || paused) return;
        if (hasHeldThisTurn) return;
        hasHeldThisTurn = true;

        if (hold == null) {
            hold = new Tetromino(current.getType(), 0, 0);
            hold.setRotation(current.getRotation());
            spawnNextPiece();
        } else {
            Tetromino oldCurrent = current;
            Tetromino newCurrent = new Tetromino(hold.getType(), spawnX(), 0);
            newCurrent.setRotation(hold.getRotation());
            if (board.canPlace(newCurrent, newCurrent.getX(), newCurrent.getY())) {
                current = newCurrent;
                hold = new Tetromino(oldCurrent.getType(), 0, 0);
                hold.setRotation(oldCurrent.getRotation());
            } else {
                gameOver = true;
                timer.stop();
                if (listener != null) listener.onGameOver(this);
            }
        }
    }

    public void togglePause() {
        if (gameOver) return;
        paused = !paused;
    }

    public boolean isGameOver() { return gameOver; }
    public int getScore() { return score; }
    public int getLevel() { return level; }
    public int getTotalLinesCleared() { return totalLinesCleared; }
    public Board getBoard() { return board; }
    public Tetromino getCurrentTetromino() { return current; }
    public Tetromino getNextTetromino() { return next; }
    public Tetromino getHoldTetromino() { return hold; }
    public int getSecondsElapsed() { return (int)((System.currentTimeMillis() - startTimeMillis) / 1000); }
    public boolean isPaused() { return paused; }
    public GameMode getMode() { return mode; }
    public GameSettings getSettings() { return settings; }
}
