package gravitoids;

import gravitoids.core.Game;
import gravitoids.math.Vec2;

import javax.swing.JFrame;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Dimension;

public final class Gravitoids {
    private Gravitoids() {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Gravitoids 2.0");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Vec2 screenSize = new Vec2(800, 800);
        Game game = new Game(screenSize);

        frame.add(game);
        frame.pack();

        frame.setSize((int) screenSize.getX(), (int) screenSize.getY());

        // disable resizing
        frame.setResizable(false);
        Dimension screenSizeDim = new Dimension((int) screenSize.getX(), (int) screenSize.getY());
        frame.setMinimumSize(screenSizeDim);
        frame.setMaximumSize(screenSizeDim);

        // center window on main monitor
        showFrameOnScreen(frame, 1);
        // frame.setLocationRelativeTo(null);

        frame.setVisible(true);

        game.startGameLoop();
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
