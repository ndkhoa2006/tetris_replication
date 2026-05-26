package tetris.ui;

import tetris.leaderboard.Leaderboard;
import tetris.model.GameMode;
import tetris.util.AudioManager;
import tetris.util.ConfigManager;
import tetris.util.GameSettings;
import tetris.util.InputConfig;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    public static final String LEADERBOARD_FILE = "leaderboard.dat";

    private final CardLayout cardLayout;
    private final JPanel root;

    private final MenuPanel menuPanel;
    private final SinglePlayerPanel singlePanel;
    private final LeaderboardPanel leaderboardPanel;
    private final SettingsPanel settingsPanel;
    private final RulesPanel rulesPanel;

    private final Leaderboard leaderboard;
    private final String playerName;

    private InputConfig inputConfig;
    private GameSettings gameSettings;

    public MainWindow(String playerName) {
        super("Tetris");
        this.playerName = playerName;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);
        setLocationRelativeTo(null);

        this.leaderboard = Leaderboard.loadFromFile(LEADERBOARD_FILE);
        this.inputConfig = ConfigManager.loadInputConfig(playerName);
        this.gameSettings = ConfigManager.loadGameSettings(playerName);

        AudioManager.playBackground();

        cardLayout = new CardLayout();
        root = new JPanel(cardLayout);

        menuPanel = new MenuPanel(this);
        singlePanel = new SinglePlayerPanel(this, leaderboard);
        leaderboardPanel = new LeaderboardPanel(this, leaderboard);
        settingsPanel = new SettingsPanel(this);
        rulesPanel = new RulesPanel(this);

        root.add(menuPanel, "menu");
        root.add(singlePanel, "single");
        root.add(leaderboardPanel, "leaderboard");
        root.add(settingsPanel, "settings");
        root.add(rulesPanel, "rules");

        add(root);
        showMenu();
    }

    public String getPlayerName() { return playerName; }
    public InputConfig getInputConfig() { return inputConfig; }
    public GameSettings getGameSettings() { return gameSettings; }

    public void updateInputConfig(InputConfig cfg) {
        this.inputConfig = cfg;
        ConfigManager.saveInputConfig(playerName, cfg);
        singlePanel.applyInputConfig();
    }

    public void updateGameSettings(GameSettings s) {
        this.gameSettings = s;
        ConfigManager.saveGameSettings(playerName, s);
    }

    public void showMenu() { cardLayout.show(root, "menu"); }

    public void startSingleEndless() {
        singlePanel.startNewGame(GameMode.SINGLE_ENDLESS);
        cardLayout.show(root, "single");
    }

    public void startSingleTime() {
        singlePanel.startNewGame(GameMode.SINGLE_TIME);
        cardLayout.show(root, "single");
    }

    public void showLeaderboard() {
        leaderboardPanel.refresh();
        cardLayout.show(root, "leaderboard");
    }

    public void showSettings() {
        settingsPanel.showKeybinds();
        cardLayout.show(root, "settings");
    }

    public void showRules() {
        rulesPanel.refresh();
        cardLayout.show(root, "rules");
    }

    public void saveLeaderboard() { leaderboard.saveToFile(LEADERBOARD_FILE); }
}
