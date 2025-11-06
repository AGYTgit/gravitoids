package com.gravityasteroids;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class GameWindow {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gravity Asteroids Clone");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            GamePanel gamePanel = new GamePanel();
            frame.add(gamePanel);

            frame.setSize(800, 600);

            frame.setLocationRelativeTo(null);

            frame.setVisible(true);

            gamePanel.startGameLoop();
        });
    }

    public static class GamePanel extends JPanel implements ActionListener {

        private static final int DELAY = 20;
        private final Timer gameTimer;

        private Asteroid a1 = new Asteroid(new Vector2D(100,100), new Vector2D(0,0), 20);
        private Asteroid a2 = new Asteroid(new Vector2D(400,100), new Vector2D(0,-3), 20);

        public GamePanel() {
            setBackground(Color.BLACK);
            setFocusable(true);

            addKeyListener(new GameKeyAdapter());

            gameTimer = new Timer(DELAY, this);
        }

        public void startGameLoop() {
            gameTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            this.a1.draw(g2d);
            this.a2.draw(g2d);

            Toolkit.getDefaultToolkit().sync();
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            this.a1.applyGForceFrom(a2);
            this.a1.move(getWidth(), getHeight(), a2);
            this.a2.move(getWidth(), getHeight(), a1);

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
                        break;
                    }
                }
            }
        }
    }
}
