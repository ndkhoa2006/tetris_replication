package tetris.leaderboard;

import tetris.model.GameMode;

import java.io.*;
import java.util.*;

public class Leaderboard implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<GameMode, List<LeaderboardEntry>> entries = new EnumMap<>(GameMode.class);

    public Leaderboard() {
        for (GameMode mode : GameMode.values()) {
            entries.put(mode, new ArrayList<>());
        }
    }

    public void addEntry(LeaderboardEntry e) {
        List<LeaderboardEntry> list = entries.get(e.getMode());
        list.add(e);
        Collections.sort(list);
        if (list.size() > 10) {
            list.remove(list.size() - 1);
        }
    }

    public List<LeaderboardEntry> getEntries(GameMode mode) {
        return Collections.unmodifiableList(entries.get(mode));
    }

    public static Leaderboard loadFromFile(String path) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))) {
            return (Leaderboard) in.readObject();
        } catch (Exception e) {
            return new Leaderboard();
        }
    }

    public void saveToFile(String path) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
