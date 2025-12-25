package com.gravitoids;

import javax.swing.JPanel;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Color;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Game extends JPanel {
    private Thread gameLoop;
    private boolean isRunning = false;

    private Ship ship;
    private List<Bullet> bulletList = Collections.synchronizedList(new ArrayList<Bullet>());
    private final List<Asteroid> asteroidList = Collections.synchronizedList(new ArrayList<Asteroid>());

    private final AsteroidSpawner spawner = new AsteroidSpawner(this.asteroidList, 1000000000, 0.99, 600, 4); // NOTE: temporary distance, needs to use screen size

    private static final int TPS_CAP = 50;
    private static final double TICK_DELAY = 1000000000.0 / TPS_CAP;
    private static final int FPS_CAP = 240;
    private static final double FRAME_DELAY = 1000000000.0 / FPS_CAP;


    public Game() {
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new GameKeyAdapter(this));

        this.ship = new Ship(new PCore(ObjectType.SHIP, new Vector2D(390, 390), new Vector2D(0, 0), 100, 8, 0.5, true, PCoreSimulationStates.PULL_ONLY, 1000000, 10), new Dimension(16, 16), 270, 0.2, this.bulletList);

        // this.asteroidList.add(new Asteroid(ObjectType.ASTEROID, new PCore(new Vector2D(250, 370), new Vector2D(0, 0), 500, 24, 0, true, PCoreSimulationStates.STATIONARY, 3, 1)));
        // this.asteroidList.add(new Asteroid(ObjectType.ASTEROID, new PCore(new Vector2D(570, 570), new Vector2D(0, 0), 200, 12, 0, true, PCoreSimulationStates.STATIONARY, 1, 1)));
        // this.asteroidList.add(new Asteroid(ObjectType.ASTEROID, new PCore(new Vector2D(570, 170), new Vector2D(0, 0), 200, 12, 0, true, PCoreSimulationStates.STATIONARY, 1, 1)));

        this.setupGameLoop();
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

    private class GameKeyAdapter extends KeyAdapter {
        private Game game;

        GameKeyAdapter(Game game) {
            this.game = game;
        }

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            switch (key) {
                case KeyEvent.VK_ESCAPE: {
                    System.exit(0);
                    break;
                } case KeyEvent.VK_SPACE: {
                    this.game.ship.setShooting(true);
                    break;
                } case KeyEvent.VK_Y: {
                    this.game.ship.setThrusting(true);
                    break;
                } case KeyEvent.VK_E: {
                    this.game.ship.setBraking(true);
                    break;
                } case KeyEvent.VK_O: {
                    this.game.ship.setRotatingCCW(true);
                    break;
                } case KeyEvent.VK_U: {
                    this.game.ship.setRotatingCW(true);
                    break;
                }
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();

            switch (key) {
                case KeyEvent.VK_SPACE: {
                    this.game.ship.setShooting(false);
                    break;
                } case KeyEvent.VK_Y: {
                    this.game.ship.setThrusting(false);
                    break;
                } case KeyEvent.VK_E: {
                    this.game.ship.setBraking(false);
                    break;
                } case KeyEvent.VK_O: {
                    this.game.ship.setRotatingCCW(false);
                    break;
                } case KeyEvent.VK_U: {
                    this.game.ship.setRotatingCW(false);
                    break;
                }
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

                ArrayList<Bullet> bulletListToBeRemoved = new ArrayList<Bullet>();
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
