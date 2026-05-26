package tetris.util;

import java.io.Serializable;

public class GameSettings implements Serializable {
    private static final long serialVersionUID = 1L;

    private int endlessSpeedMs;
    private boolean ghostEnabled;

    private int timeBaseSpeedMs;
    private int timeSpeedStepMs;
    private int timeMinSpeedMs;
    private int timeDurationSeconds;

    public static GameSettings defaultSettings() {
        GameSettings s = new GameSettings();
        s.endlessSpeedMs = 500; // player-adjustable
        s.ghostEnabled = true;
        s.timeBaseSpeedMs = 600;   // default time-mode start speed
        s.timeSpeedStepMs = 25;    // faster by 25ms every 30s
        s.timeMinSpeedMs = 50;     // cap at 50ms
        s.timeDurationSeconds = 600; // 10 minutes
        return s;
    }

    public int getEndlessSpeedMs() { return endlessSpeedMs; }
    public void setEndlessSpeedMs(int endlessSpeedMs) { this.endlessSpeedMs = endlessSpeedMs; }

    public boolean isGhostEnabled() { return ghostEnabled; }
    public void setGhostEnabled(boolean ghostEnabled) { this.ghostEnabled = ghostEnabled; }

    public int getTimeBaseSpeedMs() { return timeBaseSpeedMs; }
    public void setTimeBaseSpeedMs(int timeBaseSpeedMs) { this.timeBaseSpeedMs = timeBaseSpeedMs; }
    public int getTimeSpeedStepMs() { return timeSpeedStepMs; }
    public void setTimeSpeedStepMs(int timeSpeedStepMs) { this.timeSpeedStepMs = timeSpeedStepMs; }
    public int getTimeMinSpeedMs() { return timeMinSpeedMs; }
    public void setTimeMinSpeedMs(int timeMinSpeedMs) { this.timeMinSpeedMs = timeMinSpeedMs; }
    public int getTimeDurationSeconds() { return timeDurationSeconds; }
    public void setTimeDurationSeconds(int timeDurationSeconds) { this.timeDurationSeconds = timeDurationSeconds; }
}
