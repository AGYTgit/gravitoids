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

public class Game {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gravitoids");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            GamePanel gamePanel = new GamePanel();
            frame.add(gamePanel);

            frame.setSize(800, 800);

            showFrameOnScreen(frame, 1);

            frame.setVisible(true);

            gamePanel.startGameLoop();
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

    public static class GamePanel extends JPanel implements ActionListener {
        private static final int DELAY = 20;
        private final Timer gameTimer;

        private Ship ship;
        private ArrayList<Asteroid> asteroidList = new ArrayList<Asteroid>();

        public GamePanel() {
            setBackground(Color.BLACK);
            setFocusable(true);

            addKeyListener(new GameKeyAdapter());

            gameTimer = new Timer(DELAY, this);

            this.ship = new Ship(new PCore(new Vector2D(390,390), new Vector2D(0,0), 50, 20, true), Color.WHITE, new Dimension(8, 16), 45, 10);

            this.asteroidList.add(new Asteroid(new PCore(new Vector2D(250,370), new Vector2D(0,0), 50, 24, true), Color.RED));
            this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,570), new Vector2D(0,0), 20, 16, true), Color.CYAN));
            this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,170), new Vector2D(0,0), 20, 16, true), Color.CYAN));
        }

        public void startGameLoop() {
            gameTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            this.ship.draw(g2d);

            for (Asteroid asteroid : this.asteroidList) {
                asteroid.draw(g2d);
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            for (Asteroid targetAsteroid : this.asteroidList) {
                for (Asteroid sourceAsteroid : this.asteroidList) {
                    if (targetAsteroid == sourceAsteroid) {
                        continue;
                    }
                    targetAsteroid.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                    targetAsteroid.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
                }
            }

            this.ship.move();

            for (Asteroid asteroid : this.asteroidList) {
                asteroid.move();
            }

            repaint();
        }

        private class GameKeyAdapter extends KeyAdapter {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                switch (key) {
                    case KeyEvent.VK_ESCAPE: {
                        System.exit(0);
                        break;
                    }
                    case KeyEvent.VK_SPACE: {
                        System.out.println("Space key pressed! Ready for thrust logic.");
                        // this.ship.thrustForward();
                        break;
                    }
                }
            }
        }
    }
}
