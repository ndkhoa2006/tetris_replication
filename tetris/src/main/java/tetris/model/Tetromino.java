package tetris.model;

public class Tetromino {
    private TetrominoType type;
    private int rotation;
    private int x;
    private int y;

    public Tetromino(TetrominoType type, int x, int y) {
        this.type = type;
        this.rotation = 0;
        this.x = x;
        this.y = y;
    }

    public TetrominoType getType() { return type; }
    public int getRotation() { return rotation; }
    public void setRotation(int rotation) { this.rotation = ((rotation % 4) + 4) % 4; }
    public int[][] getShape() { return TetrominoShapes.getShape(type, rotation); }
    public void rotateClockwise() { rotation = (rotation + 1) % 4; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
}
