package com.gravitoids;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Dimension;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Gravitoids {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gravitoids");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Game game = new Game();
            frame.add(game);

            frame.setSize(800, 800);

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
