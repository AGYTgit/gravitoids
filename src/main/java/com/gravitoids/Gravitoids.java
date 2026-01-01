package com.gravitoids;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Dimension;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Gravitoids {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gravitoids");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Vector2D screenSize = new Vector2D(800, 800);
            Game game = new Game(screenSize);

            frame.add(game);
            frame.pack();

            frame.setSize(new Dimension((int)screenSize.getX(), (int)screenSize.getY()));

            // AI
            frame.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    Vector2D newSize = new Vector2D(game.getWidth(), game.getHeight());
                    game.requestUpdateScreenSize(newSize);
                }
            });

            showFrameOnScreen(frame, 1);

            frame.setVisible(true);
        });
    }

    private static void showFrameOnScreen(JFrame frame, int screenIndex) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] screenDevices = ge.getScreenDevices();

        if (screenIndex >= screenDevices.length) {
            System.err.printf("Warning: Monitor index %d is unavailable", screenIndex);
            frame.setLocationRelativeTo(null);
            return;
        }

        GraphicsDevice targetDevice = screenDevices[screenIndex];
        Rectangle monitorBounds = targetDevice.getDefaultConfiguration().getBounds();

        int newX = monitorBounds.x + (monitorBounds.width - frame.getWidth()) / 2;
        int newY = monitorBounds.y + (monitorBounds.height - frame.getHeight()) / 2;

        frame.setLocation(newX, newY);
    }
}
