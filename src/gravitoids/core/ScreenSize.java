package gravitoids.core;

import gravitoids.math.Vec2;

/**
 * Statically used class for storing, setting and getting the screenSize
 */
public final class ScreenSize {
    private static Vec2 ss = new Vec2();

    private ScreenSize() {
    }

    /**
     * Sets the screenSize
     */
    public static void setSize(Vec2 screenSize) {
        ss = screenSize;
    }

    /**
     * Gets the screenSize
     */
    public static Vec2 getSize() {
        return ss;
    }

    /**
     * Gets the screen width
     */
    public static int getWidth() {
        return (int)ss.getX();
    }

    /**
     * Gets the screen height
     */
    public static int getHeight() {
        return (int)ss.getY();
    }
}
