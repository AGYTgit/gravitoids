package gravitoids.core.overlay;

import gravitoids.core.ScreenSize;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.util.ArrayList;

/**
 * An abstract overlay for the game's screens (i.e. Start, Pause, ...)
 */
public abstract class Overlay {
    /**
     * Draws the overlay's HEADING and BODY onte the g2d
     */
    protected void draw(Graphics2D g2d, Font font, Color textColor, String heading, ArrayList<String> body) {
        int width = (int)ScreenSize.getSize().getX();
        int height = (int)ScreenSize.getSize().getY();
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(0, 0, width, height);

        height *= 0.45;

        g2d.setColor(textColor);
        g2d.setFont(font.deriveFont(48f));
        this.drawCenteredString(g2d, heading, height);

        height += 60;
        for (String line : body) {
            height += 25;
            g2d.setFont(font.deriveFont(18f));
            this.drawCenteredString(g2d, line, height);
        }
    }

    /**
     * Draws a centered string on the g2d
     */
    protected void drawCenteredString(Graphics2D g2d, String text, int y) {
        FontMetrics metrics = g2d.getFontMetrics();
        int x = ((int)ScreenSize.getSize().getX() - metrics.stringWidth(text)) / 2;
        g2d.drawString(text, x, y);
    }
}
