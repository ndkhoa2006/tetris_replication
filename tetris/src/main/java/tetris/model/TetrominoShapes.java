package tetris.model;

public class TetrominoShapes {

    private static int[][] copy(int[][] src) {
        int[][] dst = new int[4][4];
        for (int r = 0; r < 4; r++) {
            System.arraycopy(src[r], 0, dst[r], 0, 4);
        }
        return dst;
    }

    private static int[][] rotateClockwise(int[][] shape) {
        int[][] res = new int[4][4];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                res[c][3 - r] = shape[r][c];
            }
        }
        return res;
    }

    public static int[][] getShape(TetrominoType type, int rotation) {
        int[][] base = switch (type) {
            case I -> new int[][]{
                    {0, 0, 0, 0},
                    {1, 1, 1, 1},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case O -> new int[][]{
                    {0, 1, 1, 0},
                    {0, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case T -> new int[][]{
                    {0, 1, 0, 0},
                    {1, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case S -> new int[][]{
                    {0, 1, 1, 0},
                    {1, 1, 0, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case Z -> new int[][]{
                    {1, 1, 0, 0},
                    {0, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case J -> new int[][]{
                    {1, 0, 0, 0},
                    {1, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
            case L -> new int[][]{
                    {0, 0, 1, 0},
                    {1, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            };
        };
        int[][] shape = copy(base);
        rotation = ((rotation % 4) + 4) % 4;
        for (int i = 0; i < rotation; i++) {
            shape = rotateClockwise(shape);
        }
        return shape;
    }
}
