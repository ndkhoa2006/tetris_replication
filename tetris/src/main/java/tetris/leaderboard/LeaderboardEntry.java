package tetris.leaderboard;

import tetris.model.GameMode;

import java.io.Serializable;
import java.time.LocalDateTime;

public class LeaderboardEntry implements Serializable, Comparable<LeaderboardEntry> {
    private static final long serialVersionUID = 1L;

    private final String playerName;
    private final int score;
    private final GameMode mode;
    private final int timeSeconds;
    private final int speedMs; // for endless mode
    private final LocalDateTime dateTime;

    public LeaderboardEntry(String playerName, int score, GameMode mode, int timeSeconds, int speedMs) {
        this.playerName = playerName;
        this.score = score;
        this.mode = mode;
        this.timeSeconds = timeSeconds;
        this.speedMs = speedMs;
        this.dateTime = LocalDateTime.now();
    }

    public String getPlayerName() { return playerName; }
    public int getScore() { return score; }
    public GameMode getMode() { return mode; }
    public int getTimeSeconds() { return timeSeconds; }
    public int getSpeedMs() { return speedMs; }
    public LocalDateTime getDateTime() { return dateTime; }

    @Override
    public int compareTo(LeaderboardEntry o) {
        if (this.mode != o.mode) {
            return Integer.compare(o.score, this.score);
        }
        // Time mode: sort by score desc, then time desc (best score, longest time)
        if (mode == GameMode.SINGLE_TIME) {
            if (this.score != o.score) {
                return Integer.compare(o.score, this.score);
            }
            return Integer.compare(o.timeSeconds, this.timeSeconds);
        }
        // Endless: score desc, then time desc, then faster speed (smaller ms) first
        if (this.score != o.score) {
            return Integer.compare(o.score, this.score);
        }
        if (this.timeSeconds != o.timeSeconds) {
            return Integer.compare(o.timeSeconds, this.timeSeconds);
        }
        return Integer.compare(this.speedMs, o.speedMs);
    }
}
