package gg.striker.client;

import java.awt.Robot;
import java.awt.event.KeyEvent;

public final class MediaControls {
    private MediaControls() {}

    public static boolean send(int keyCode) {
        try {
            Robot robot = new Robot();
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public static boolean playPause() { return send(KeyEvent.VK_MEDIA_PLAY_PAUSE); }
    public static boolean next() { return send(KeyEvent.VK_MEDIA_NEXT_TRACK); }
    public static boolean previous() { return send(KeyEvent.VK_MEDIA_PREV_TRACK); }
}
