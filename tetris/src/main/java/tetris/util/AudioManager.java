package tetris.util;

import javax.sound.sampled.*;
import java.net.URL;

public class AudioManager {
    private static Clip bgmClip;

    public static void playBackground() {
        stopBackground();
        try {
            URL url = AudioManager.class.getResource("/sfx/bgm.wav");
            if (url == null) {
                System.err.println("BGM resource /sfx/bgmfile not found on classpath");
                return;
            }
            AudioInputStream ais = AudioSystem.getAudioInputStream(url);
            bgmClip = AudioSystem.getClip();
            bgmClip.open(ais);
            bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopBackground() {
        if (bgmClip != null) {
            bgmClip.stop();
            bgmClip.close();
            bgmClip = null;
        }
    }
}
