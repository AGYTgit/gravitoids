package gravitoids;

import gravitoids.core.Game;
import gravitoids.core.ScreenSize;
import gravitoids.math.Vec2;

import javax.swing.JFrame;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Dimension;

/**
 * Contains main
 */
public final class Gravitoids {
    private Gravitoids() {
    }

    /**
     * Entry point, initializes JFrame and creates Game
     */
    public static void main() {
        JFrame frame = new JFrame("Gravitoids 2.0");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ScreenSize.setSize(new Vec2(800, 800));
        Game game = new Game();

        frame.setSize((int)ScreenSize.getWidth(), (int)ScreenSize.getHeight());

        frame.setResizable(false);
        Dimension screenSizeDim = new Dimension((int)ScreenSize.getWidth(), (int)ScreenSize.getHeight());
        frame.setMinimumSize(screenSizeDim);
        frame.setMaximumSize(screenSizeDim);

        showFrameOnScreen(frame, 1);
        // frame.setLocationRelativeTo(null);

        frame.add(game);
        frame.setVisible(true);
    }

    /**
     * AI was used to create this method.
     * Source: gemini.google.com
     */
    private static void showFrameOnScreen(JFrame frame, int screenIndex) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] screenDevices = ge.getScreenDevices();

        if (screenIndex >= screenDevices.length) {
            System.err.printf("Warning: Monitor index %d is unavailable\n", screenIndex);
            frame.setLocationRelativeTo(null);
            return;
        }

        GraphicsDevice targetDevice = screenDevices[screenIndex];
        Rectangle monitorBounds = targetDevice.getDefaultConfiguration().getBounds();

        int newX = monitorBounds.x + (monitorBounds.width - frame.getWidth()) / 2;
        int newY = monitorBounds.y + (monitorBounds.height - frame.getHeight()) / 2;

        frame.setLocation(newX, newY);
    }
    // -- end ---
}
