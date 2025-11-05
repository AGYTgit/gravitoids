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

        private static final int DELAY = 1;
        private final Timer gameTimer;

        private int objectX = 50;
        private int objectY = 50;
        private int velocityX = 20;
        private int velocityY = 10;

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

            g2d.setColor(Color.CYAN);
            g2d.fillOval(objectX, objectY, 30, 30);

            Toolkit.getDefaultToolkit().sync();
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            objectX += velocityX;
            objectY += velocityY;

            if (objectX <= 0 || objectX + 30 >= getWidth()) {
                velocityX = -velocityX;
            }
            if (objectY <= 0 || objectY + 30 >= getHeight()) {
                velocityY = -velocityY;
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
                        break;
                    }
                }
            }
        }
    }
}
