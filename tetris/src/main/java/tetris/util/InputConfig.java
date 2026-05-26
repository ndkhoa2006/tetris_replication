package tetris.util;

import java.io.Serializable;
import java.awt.event.KeyEvent;

public class InputConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    private int left;
    private int right;
    private int softDrop;
    private int rotateRight;
    private int hardDrop;
    private int hold;
    private int pause;

    public static InputConfig defaultConfig() {
        InputConfig c = new InputConfig();
        c.left = KeyEvent.VK_A;
        c.right = KeyEvent.VK_D;
        c.softDrop = KeyEvent.VK_S;
        c.rotateRight = KeyEvent.VK_W;
        c.hardDrop = KeyEvent.VK_SPACE;
        c.hold = KeyEvent.VK_C;
        c.pause = KeyEvent.VK_P;
        return c;
    }

    public static String keyText(int keyCode) {
        return KeyEvent.getKeyText(keyCode);
    }

    public int getLeft() { return left; }
    public void setLeft(int left) { this.left = left; }
    public int getRight() { return right; }
    public void setRight(int right) { this.right = right; }
    public int getSoftDrop() { return softDrop; }
    public void setSoftDrop(int softDrop) { this.softDrop = softDrop; }
    public int getRotateRight() { return rotateRight; }
    public void setRotateRight(int rotateRight) { this.rotateRight = rotateRight; }
    public int getHardDrop() { return hardDrop; }
    public void setHardDrop(int hardDrop) { this.hardDrop = hardDrop; }
    public int getHold() { return hold; }
    public void setHold(int hold) { this.hold = hold; }
    public int getPause() { return pause; }
    public void setPause(int pause) { this.pause = pause; }
}
