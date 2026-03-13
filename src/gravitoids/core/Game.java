package gravitoids.core;

import gravitoids.math.Vec2;

import javax.swing.JPanel;

import java.awt.Color;

public final class Game extends JPanel {
    private Vec2 screensize;
    private Thread gameLoop;
    private boolean isRunning = false;

    public Game(Vec2 screenSize) {
        this.screensize = screensize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();
        this.startGameLoop();
    }

    public void startGameLoop() {
        this.isRunning = true;
        this.gameLoop.start();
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
                    frameST = System.nanoTime();
                }
            }
        }, "GameLoopThread");
    }
}
