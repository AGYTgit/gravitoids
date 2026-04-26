package gravitoids.core.overlay;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;

public final class GameOverOverlay extends Overlay {
    private static final String HEADING = "GAME OVER";
    private static final ArrayList<String> BODY = new ArrayList<>();
    static {
        BODY.add("SPACE to Restart");
        BODY.add("BACKSPACE to go Back");
    }

    public void draw(Graphics2D g2d, Font font, Color textColor) {
        super.draw(g2d, font, textColor, HEADING, BODY);
    }
}
