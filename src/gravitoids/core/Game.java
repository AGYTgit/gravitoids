package gravitoids.core;

import gravitoids.math.Vec2;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.Scout;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public final class Game extends JPanel {
    private Vec2 screenSize;
    private Thread gameLoop;
    private boolean isRunning = false;

    private Ship ship;

    public Game(Vec2 screenSize) {
        this.screenSize = screenSize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();

        this.createShip();
    }

    public void startGameLoop() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    public void createShip() {
        this.ship = new Scout(this.screenSize);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        this.ship.draw(g2d);
    }

    public void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long tickST = System.nanoTime();
            long frameST = System.nanoTime();
            long tickDT = 0;
            long frameDT = 0;

            final long TPSTarget = 50;
            final long TPSDelay = 1000000000 / TPSTarget;
            final long FPSTarget = 240;
            final long FPSDelay = 1000000000 / FPSTarget;

            double fps = 0;

            while (this.isRunning) {
                long startTime = System.nanoTime();

                tickDT = startTime - tickST;
                frameDT = startTime - frameST;

                if (tickDT >= TPSDelay) {
                    System.out.printf("tps\n");
                    tickST = System.nanoTime();
                }

                if (frameDT >= FPSDelay) {
                    // System.out.printf("fps\n");
                    this.repaint();
                    frameST = System.nanoTime();
                }
            }
        }, "GameLoopThread");
    }
}
