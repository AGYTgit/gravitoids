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
        this.spawner.setActive(true);
        this.createStartMenu();
        this.createPauseMenu();
        this.startMenu.setVisibility(true);
        // this.pauseMenu.setVisibility(true);

        this.addMouseListener(new GameMouseAdapter(this, this.startMenu, this.pauseMenu));
        this.addKeyListener(new GameKeyAdapter(this.ship, this.startMenu, this.pauseMenu));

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
            new Vector2D(
                (this.screenSize.getX() - 270) / 2,
                (this.screenSize.getY() - 63) / 2 - 80
            ),
            new Vector2D(270, 63),
            "src/sprites/startButton.png",
            "src/sprites/startButtonPressed.png"
        ));
        this.startMenu.addButton(new Button(
            new Vector2D(
                (this.screenSize.getX() - 270) / 2,
                (this.screenSize.getY() - 63) / 2
            ),
            new Vector2D(270, 63),
            "src/sprites/startButton.png",
            "src/sprites/startButtonPressed.png"
        ));
        this.startMenu.addButton(new Button(
            new Vector2D(
                (this.screenSize.getX() - 270) / 2,
                (this.screenSize.getY() - 63) / 2 + 80
            ),
            new Vector2D(270, 63),
            "src/sprites/startButton.png",
            "src/sprites/startButtonPressed.png"
        ));
    }

    private void createPauseMenu() {
        this.pauseMenu.addButton(new Button(
            new Vector2D(
                (this.screenSize.getX() - 270) / 2,
                (this.screenSize.getY() - 63) / 2 - 40
            ),
            new Vector2D(270, 63),
            "src/sprites/startButtonPressed.png",
            "src/sprites/startButton.png"
        ));
        this.pauseMenu.addButton(new Button(
            new Vector2D(
                (this.screenSize.getX() - 270) / 2,
                (this.screenSize.getY() - 63) / 2 + 40
            ),
            new Vector2D(270, 63),
            "src/sprites/startButtonPressed.png",
            "src/sprites/startButton.png"
        ));
    }

    public void start() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        this.startMenu.draw(g2d);
        this.pauseMenu.draw(g2d);

        if (this.startMenu.getVisibility() ||
            this.pauseMenu.getVisibility()) {
            g2d.dispose();
            return;
        }

        this.ship.draw(g2d);

        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; ++i) {
            this.asteroidList.get(i).draw(g2d);
        }

        for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; ++i) {
            this.bulletList.get(i).draw(g2d);
        }

        g2d.dispose();
    }

    private void applyGravityBetweenObjects() {
        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; ++i) {
            this.ship.getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            this.asteroidList.get(i).getPCore().applyGForceFrom(this.ship.getPCore());

            for (int j = i + 1; j < this.asteroidList.size() && this.asteroidList.get(j) != null; ++j) {
                this.asteroidList.get(j).getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            }

            for (int j = 0; j < this.bulletList.size() && this.bulletList.get(j) != null; ++j) {
                this.bulletList.get(j).getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            }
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
        this.ship.update();

        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; i++) {
            this.asteroidList.get(i).update();
        }

        for (int i = 0; i < bulletList.size() && this.bulletList.get(i) != null; i++) {
            this.bulletList.get(i).update();
        }

    }

    private void handleCollisionBetweenObjects() {
        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; i++) {
            this.ship.getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());

            for (int j = i + 1; j < this.asteroidList.size() && this.asteroidList.get(j) != null; j++) {
                this.asteroidList.get(j).getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());
            }

            for (int j = 0; j < bulletList.size() && this.bulletList.get(j) != null; j++) {
                this.bulletList.get(j).getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());
            }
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
