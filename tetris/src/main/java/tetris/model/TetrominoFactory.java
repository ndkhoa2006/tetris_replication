package tetris.model;

import java.util.Random;

public class TetrominoFactory {
    private static final Random RANDOM = new Random();

    public static Tetromino randomTetromino(int boardCols) {
        TetrominoType[] types = TetrominoType.values();
        TetrominoType type = types[RANDOM.nextInt(types.length)];
        int x = boardCols / 2 - 2;
        int y = 0;
        return new Tetromino(type, x, y);
    }
}
