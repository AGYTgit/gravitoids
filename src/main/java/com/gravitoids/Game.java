package com.gravitoids;

import javax.swing.JPanel;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Game extends JPanel {
    private Thread gameLoop;
    private boolean isRunning = false;

    private Vector2D screenSize;

    private ArrayList<Bullet> bulletList = new ArrayList<Bullet>();
    private final ArrayList<Asteroid> asteroidList = new ArrayList<Asteroid>();

    private boolean bulletListLock = false;
    private boolean asteroidListLock = false;

    private Ship ship;
    private AsteroidSpawner spawner;

    private final int TPS_CAP = 50;
    private final double TICK_DELAY = 1000000000.0 / TPS_CAP;
    private final int FPS_CAP = 240;
    private final double FRAME_DELAY = 1000000000.0 / FPS_CAP;

    private final Menu startMenu = new Menu();
    private final Menu pauseMenu = new Menu();

    public Game(Vector2D screenSize) {
        this.screenSize = screenSize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.createShip();
        this.createSpawner();
        this.createStartMenu();
        this.startMenu.setVisibility(true);

        this.addMouseListener(new GameMouseAdapter(this, this.startMenu, this.pauseMenu));
        this.addKeyListener(new GameKeyAdapter(this.ship));

        this.setupGameLoop();
        this.start();
    }

    private void createShip() {
        Vector2D shipSize = new Vector2D(16, 16);
        Vector2D shipPosition = this.screenSize.subtract(shipSize).scalarMultiply(0.5);
        Vector2D shipVelocity = new Vector2D(0, 0);
        double shipMass = 100;
        double shipCollisionManifoldRadius = 8;
        double shipGravitiResistance = 0.5;
        boolean shipIsCollision = true;
        PCoreSimulationStates shipPCoreSimulationState = PCoreSimulationStates.PULL_ONLY;
        int shipHealth = 1000000;
        int shipDamage = 10;
        PCore shipPCore = new PCore(this.screenSize, ObjectType.SHIP, shipPosition, shipVelocity, shipMass, shipCollisionManifoldRadius, shipGravitiResistance, shipIsCollision, shipPCoreSimulationState, shipHealth, shipDamage);

        int shipRotation = 270;
        double shipThrustStrenght = 0.2;
        this.ship = new Ship(this.screenSize, shipPCore, shipSize, shipRotation, shipThrustStrenght, this.bulletList);
    }

    private void createSpawner() {
        this.spawner = new AsteroidSpawner(
            this.screenSize,
            this.asteroidList,
            1000000000,
            0.99,
            4
        );
    }

    private void createStartMenu() {
        this.startMenu.addButton(new Button(
            new Vector2D(10, 10),
            new Vector2D(270, 63),
            "src/sprites/startButton.png",
            "src/sprites/startButtonPressed.png"
        ));
        this.startMenu.addButton(new Button(
            new Vector2D(10, 83),
            new Vector2D(270, 63),
            "src/sprites/startButtonPressed.png",
            "src/sprites/startButton.png"
        ));
    }

    private void createPauseMenu() {}

    public void start() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    @Override
    protected void paintComponent(Graphics g) { // TODO: make a manual lock on lists (global variable) make it wait until it's unlocket
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        this.startMenu.draw(g2d);

        if (this.startMenu.getVisibility() ||
            this.pauseMenu.getVisibility()) {
            g2d.dispose();
            return;
        }

        this.ship.draw(g2d);

        if (!this.asteroidListLock) {
            this.asteroidListLock = true;
            for (Asteroid asteroid : this.asteroidList) {
                asteroid.draw(g2d);
            }
            this.asteroidListLock = false;
        }

        if (!this.bulletListLock) {
            this.bulletListLock = true;
            for (Bullet bullet : this.bulletList) {
                bullet.draw(g2d);
            }
            this.bulletListLock = false;
        }

        g2d.dispose();
    }

    private void applyGravityBetweenObjects() {
        if (!this.asteroidListLock) {
            this.asteroidListLock = true;
            for (Asteroid sourceAsteroid : this.asteroidList) {
                this.ship.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                sourceAsteroid.getPCore().applyGForceFrom(this.ship.getPCore());

                for (Asteroid targetAsteroid : this.asteroidList) {
                    if (targetAsteroid == sourceAsteroid) {
                        continue;
                    }
                    targetAsteroid.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                }

                if (!this.bulletListLock) {
                    this.bulletListLock = true;
                    for (Bullet bullet : this.bulletList) {
                        bullet.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                    }
                    this.bulletListLock = false;
                }
            }
            this.asteroidListLock = false;
        }

        // for (Bullet sourceBullet : this.bulletList) {
        //     this.ship.getPCore().applyGForceFrom(sourceBullet.getPCore());
        //     sourceBullet.getPCore().applyGForceFrom(this.ship.getPCore());
        //
        //     for (Bullet targetBullet : this.bulletList) {
        //         if (targetBullet == sourceBullet) {
        //             continue;
        //         }
        //         targetBullet.getPCore().applyGForceFrom(sourceBullet.getPCore());
        //     }
        // }
    }

    private void updateObjects() {
        if (!this.asteroidListLock) {
            this.asteroidListLock = true;
            for (Asteroid asteroid : this.asteroidList) {
                asteroid.update();
            }
            this.asteroidListLock = false;
        }

        if (!this.bulletListLock) {
            this.bulletListLock = true;
            this.ship.update();

            for (int i = 0; i < bulletList.size(); i++) {
                this.bulletList.get(i).update();
            }
            this.bulletListLock = false;
        }
    }

    private void handleCollisionBetweenObjects() {
        if (!this.asteroidListLock) {
            this.asteroidListLock = true;
            for (Asteroid sourceAsteroid : this.asteroidList) {
                this.ship.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());

                for (Asteroid targetAsteroid : this.asteroidList) {
                    if (targetAsteroid == sourceAsteroid) {
                        continue;
                    }
                    targetAsteroid.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
                }

                if (!this.bulletListLock) {
                    this.bulletListLock = true;
                    for (int i = 0; i < bulletList.size(); i++) {
                        this.bulletList.get(i).getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
                    }
                    this.bulletListLock = false;
                }
            }
            this.asteroidListLock = false;
        }

        // synchronized (this.bulletList) { // BUG: bullet collides with ship on it's spawn
        //     for (Bullet sourceBullet : this.bulletList) {
        //         this.ship.getPCore().handleCollisionFrom(sourceBullet.getPCore());
        //     }
        // }
    }

    public void removeDeadObjects() {
        this.asteroidList.removeIf(a -> a.getPCore().isDead()); // TODO: fiqure out how this works
        this.bulletList.removeIf(b -> b.getPCore().isDead());
    }

    private void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long tickStartTime = System.nanoTime();
            long frameStartTime = System.nanoTime();
            long tickDeltaTime = 0;
            long frameDeltaTime = 0;

            double pFps = 0;
            double fps = 0;

            while (this.isRunning) {
                long currentTimeNanos = System.nanoTime();
                tickDeltaTime = currentTimeNanos - tickStartTime;
                frameDeltaTime = currentTimeNanos - frameStartTime;

                if (frameDeltaTime > 0) {
                    pFps = fps;
                    fps = 1 / (frameDeltaTime / (double)1000000000);
                } else {
                    fps = FPS_CAP;
                }

                if (frameDeltaTime >= FRAME_DELAY) {
                    // System.out.printf("FPS: %.0f\n", fps);
                    frameStartTime = System.nanoTime();

                    int pressedButtonIndex = this.startMenu.getAndResetPressedButtonIndex();
                    switch (pressedButtonIndex) {
                        case 0: {
                            System.out.printf("i out: %d\n", pressedButtonIndex);
                            System.out.printf("start\n");
                            this.startMenu.setVisibility(false);
                            break;
                        } case 1: {
                            System.out.printf("i out: %d\n", pressedButtonIndex);
                            System.out.printf("exit\n");
                            System.exit(0);
                            break;
                        }
                    }

                    this.repaint();
                }

                if (this.startMenu.getVisibility() ||
                    this.pauseMenu.getVisibility()) {
                    continue;
                }

                if (tickDeltaTime >= TICK_DELAY) {
                    tickStartTime = System.nanoTime();

                    this.updateObjects();
                    this.spawner.spawn(tickStartTime);
                    this.applyGravityBetweenObjects();
                    this.handleCollisionBetweenObjects();

                    if (this.ship.getPCore().isDead()) {
                        this.isRunning = false;
                        System.out.printf("game over\n");
                    }

                    this.removeDeadObjects();
                }

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "GameLoopThread");
    }
}
