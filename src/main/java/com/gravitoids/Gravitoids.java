package com.gravitoids;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Gravitoids {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gravitoids");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Vector2D screenSize1 = new Vector2D(1920, 1080);
            Vector2D screenSize = new Vector2D(800, 800);
            Vector2D screenSize2 = new Vector2D(400, 400);

            Game game = new Game(screenSize);
            frame.add(game);

            frame.setSize((int)screenSize.getX(), (int)screenSize.getY());

            showFrameOnScreen(frame, 1);

            frame.setVisible(true);

            game.start();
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
