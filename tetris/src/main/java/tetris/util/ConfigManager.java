package tetris.util;

import java.io.*;

public class ConfigManager {
    private static final String SAVE_DIR = "save_data";

    private static File ensureDir() {
        File dir = new File(SAVE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static InputConfig loadInputConfig(String playerName) {
        ensureDir();
        File file = new File(SAVE_DIR, playerName + "_keys.dat");
        if (!file.exists()) {
            return InputConfig.defaultConfig();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (obj instanceof InputConfig cfg) {
                return cfg;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return InputConfig.defaultConfig();
    }

    public static void saveInputConfig(String playerName, InputConfig cfg) {
        ensureDir();
        File file = new File(SAVE_DIR, playerName + "_keys.dat");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(cfg);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static GameSettings loadGameSettings(String playerName) {
        ensureDir();
        File file = new File(SAVE_DIR, playerName + "_game.dat");
        if (!file.exists()) {
            return GameSettings.defaultSettings();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (obj instanceof GameSettings s) {
                return s;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return GameSettings.defaultSettings();
    }

    public static void saveGameSettings(String playerName, GameSettings s) {
        ensureDir();
        File file = new File(SAVE_DIR, playerName + "_game.dat");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(s);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
