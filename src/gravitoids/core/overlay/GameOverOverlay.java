package gravitoids.core.overlay;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;

/**
 * An overlay for the Game Over screen
 */
public final class GameOverOverlay extends Overlay {
    private static final String HEADING = "GAME OVER";
    private static final ArrayList<String> BODY = new ArrayList<>();
    static {
        BODY.add("SPACE to Restart");
        BODY.add("BACKSPACE to go Back");
    }

    /**
     * Calls propagates the parameters along with HEADING and BODY to super.draw()
     */
    public void draw(Graphics2D g2d, Font font, Color textColor) {
        super.draw(g2d, font, textColor, HEADING, BODY);
    }
}
