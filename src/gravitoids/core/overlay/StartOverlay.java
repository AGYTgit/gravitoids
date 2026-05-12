package gravitoids.core.overlay;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;

/**
 * An overlay for the Pause screen
 */
public final class StartOverlay extends Overlay {
    private static final String HEADING = "GRAVITOIDS 2.0";
    private static final ArrayList<String> BODY = new ArrayList<>();
    static {
        BODY.add("SPACE to Start");
        BODY.add("BACKSPACE to Exit");
        BODY.add("");
        BODY.add("WASD/YOEU to Move");
        BODY.add("Space to Shoot");
        BODY.add("Shift to use PowerUp");
    }

    /**
     * Calls propagates the parameters along with HEADING and BODY to super.draw()
     */
    public void draw(Graphics2D g2d, Font font, Color textColor) {
        super.draw(g2d, font, textColor, HEADING, BODY);
    }
}
