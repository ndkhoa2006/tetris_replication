package tetris.model;

public class Board {
    private final int rows;
    private final int cols;
    private final int[][] grid; // -1 empty, otherwise tetromino ordinal

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
        clear();
    }

    public void clear() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = -1;
            }
        }
    }

    public boolean canPlace(Tetromino t, int newX, int newY) {
        int[][] shape = t.getShape();
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (shape[r][c] == 0) continue;
                int br = newY + r;
                int bc = newX + c;
                if (br < 0 || br >= rows || bc < 0 || bc >= cols) return false;
                if (grid[br][bc] != -1) return false;
            }
        }
        return true;
    }

    public void lockTetromino(Tetromino t) {
        int[][] shape = t.getShape();
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (shape[r][c] == 0) continue;
                int br = t.getY() + r;
                int bc = t.getX() + c;
                if (br >= 0 && br < rows && bc >= 0 && bc < cols) {
                    grid[br][bc] = t.getType().ordinal();
                }
            }
        }
    }

    public int clearFullLines() {
        int lines = 0;
        for (int r = 0; r < rows; r++) {
            boolean full = true;
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == -1) {
                    full = false;
                    break;
                }
            }
            if (full) {
                lines++;
                for (int rr = r; rr > 0; rr--) {
                    System.arraycopy(grid[rr - 1], 0, grid[rr], 0, cols);
                }
                for (int c = 0; c < cols; c++) grid[0][c] = -1;
            }
        }
        return lines;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getCell(int r, int c) { return grid[r][c]; }
}
