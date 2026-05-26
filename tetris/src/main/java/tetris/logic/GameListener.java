package tetris.logic;

public interface GameListener {
    void onGameUpdated();
    void onGameOver(GameController source);
}
