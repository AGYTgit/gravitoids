package gravitoids.core;

import gravitoids.math.Vec2;

public final class ScreenSize {
    private static Vec2 ss = new Vec2();

    private ScreenSize() {}

    public static void setSize(Vec2 screenSize) {
        ss = screenSize;
    }

    public static Vec2 getSize() {
        return ss;
    }

    public static int getWidth() {
        return (int) ss.getX();
    }

    public static int getHeight() {
        return (int) ss.getY();
    }
}
