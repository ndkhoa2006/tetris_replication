package tetris.logic;

public class ClassicScoring implements ScoringStrategy {
    @Override
    public int computeBasePoints(int linesCleared) {
        return switch (linesCleared) {
            case 1 -> 100;
            case 2 -> 300;
            case 3 -> 500;
            case 4 -> 800;
            default -> 0;
        };
    }
}
