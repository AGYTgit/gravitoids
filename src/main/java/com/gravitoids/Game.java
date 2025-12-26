package com.gravitoids;

import javax.swing.JPanel;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Game extends JPanel {
    private Thread gameLoop;
    private boolean isRunning = false;

    private Vector2D screenSize;

    private List<Bullet> bulletList = Collections.synchronizedList(new ArrayList<Bullet>());
    private final List<Asteroid> asteroidList = Collections.synchronizedList(new ArrayList<Asteroid>());

    private Ship ship;
    private AsteroidSpawner spawner;

    private static final int TPS_CAP = 50;
    private static final double TICK_DELAY = 1000000000.0 / TPS_CAP;
    private static final int FPS_CAP = 240;
    private static final double FRAME_DELAY = 1000000000.0 / FPS_CAP;


    public Game(Vector2D screenSize) {
        this.screenSize = screenSize;

        this.createShip();
        this.createSpawner();

        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new GameKeyAdapter(this.ship));

        this.setupGameLoop();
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
            1000,
            0.99,
            4
        );
    }

    public void start() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        this.ship.draw(g2d);

        synchronized (this.asteroidList) {
            for (Asteroid asteroid : this.asteroidList) {
                asteroid.draw(g2d);
            }
        }

        synchronized (this.bulletList) {
            for (Bullet bullet : this.bulletList) {
                bullet.draw(g2d);
            }
        }
    }

    private void applyGravityBetweenObjects() {
        synchronized (this.asteroidList) {
            for (Asteroid sourceAsteroid : this.asteroidList) {
                this.ship.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                sourceAsteroid.getPCore().applyGForceFrom(this.ship.getPCore());

                for (Asteroid targetAsteroid : this.asteroidList) {
                    if (targetAsteroid == sourceAsteroid) {
                        continue;
                    }
                    targetAsteroid.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                }

                synchronized (this.bulletList) {
                    for (Bullet targetBullet : this.bulletList) {
                        targetBullet.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                        // sourceAsteroid.getPCore().applyGForceFrom(targetBullet.getPCore());
                    }
                }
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

        synchronized (this.asteroidList) {
            for (Asteroid asteroid : this.asteroidList) {
                asteroid.update();
            }
        }

        synchronized (this.bulletList) {
            for (Bullet bullet : this.bulletList) {
                bullet.update();
            }
        }
    }

    private void handleCollisionBetweenObjects() {
        synchronized (this.asteroidList) {
            for (Asteroid sourceAsteroid : this.asteroidList) {
                this.ship.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());

                for (Asteroid targetAsteroid : this.asteroidList) {
                    if (targetAsteroid == sourceAsteroid) {
                        continue;
                    }
                    targetAsteroid.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
                }

                synchronized (this.bulletList) {
                    for (Bullet targetBullet : this.bulletList) {
                        targetBullet.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
                    }
                }
            }
        }

        // synchronized (this.bulletList) { // BUG: bullet collides with ship on it's spawn
        //     for (Bullet sourceBullet : this.bulletList) {
        //         this.ship.getPCore().handleCollisionFrom(sourceBullet.getPCore());
        //     }
        // }
    }

    public void removeDeadObjects() {
        synchronized (this.asteroidList) {
            ArrayList<Asteroid> AsteroidListToBeRemoved = new ArrayList<Asteroid>();
            for (Asteroid asteroid : this.asteroidList) {
                if (asteroid.getPCore().isDead()) {
                    AsteroidListToBeRemoved.add(asteroid);
                }
            }
            this.asteroidList.removeAll(AsteroidListToBeRemoved);
        }

        synchronized (this.bulletList) {
            ArrayList<Bullet> bulletListToBeRemoved = new ArrayList<Bullet>();
            for (Bullet bullet : this.bulletList) {
                if (bullet.getPCore().isDead()) {
                    bulletListToBeRemoved.add(bullet);
                }
            }
            this.bulletList.removeAll(bulletListToBeRemoved);
        }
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
                    System.out.printf("FPS: %.0f\n", fps);
                    frameStartTime = System.nanoTime();

                    this.repaint();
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
            }
        });
    }
}
