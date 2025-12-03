package com.gravitoids;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Color;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Game extends JPanel {
    private Thread gameLoop;
    private boolean isRunning = false;

    private Ship ship;
    private ArrayList<Bullet> bullets = new ArrayList<Bullet>();
    private final ArrayList<Asteroid> asteroidList = new ArrayList<Asteroid>();

    public Game() {
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new GameKeyAdapter(this));

        this.ship = new Ship(new PCore(new Vector2D(390,390), new Vector2D(0,0), 100, 8, 0.5, true, PCoreSimulationStates.PULL_ONLY), new Dimension(16, 16), 270, 0.2, this.bullets);

        this.asteroidList.add(new Asteroid(new PCore(new Vector2D(250,370), new Vector2D(0,0), 500, 24, 0, true, PCoreSimulationStates.STATIONARY)));
        this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,570), new Vector2D(0,0), 200, 12, 0, true, PCoreSimulationStates.STATIONARY)));
        this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,170), new Vector2D(0,0), 200, 12, 0, true, PCoreSimulationStates.STATIONARY)));

        this.setupGameLoop();
    }

    public void start() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        this.ship.draw(g2d);

        for (Asteroid asteroid : this.asteroidList) {
            asteroid.draw(g2d);
        }

        for (Bullet bullet : this.bullets) {
            bullet.draw(g2d);
        }
    }

    private class GameKeyAdapter extends KeyAdapter {
        private Game game;

        public GameKeyAdapter(Game game) {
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
                    this.game.ship.setThrust(true);
                    break;
                } case KeyEvent.VK_E: {
                    this.game.ship.setBrake(true);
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
                    this.game.ship.setThrust(false);
                    break;
                } case KeyEvent.VK_E: {
                    this.game.ship.setBrake(false);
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
        for (Asteroid sourceAsteroid : this.asteroidList) {
            this.ship.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
            sourceAsteroid.getPCore().applyGForceFrom(this.ship.getPCore());

            for (Asteroid targetAsteroid : this.asteroidList) {
                if (targetAsteroid == sourceAsteroid) {
                    continue;
                }
                targetAsteroid.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
            }

            for (Bullet targetBullet : this.bullets) {
                targetBullet.getPCore().applyGForceFrom(sourceAsteroid.getPCore());
                // sourceAsteroid.getPCore().applyGForceFrom(targetBullet.getPCore());
            }
        }
        // for (Bullet sourceBullet : this.bullets) {
        //     this.ship.getPCore().applyGForceFrom(sourceBullet.getPCore());
        //     sourceBullet.getPCore().applyGForceFrom(this.ship.getPCore());
        //
        //     for (Bullet targetBullet : this.bullets) {
        //         if (targetBullet == sourceBullet) {
        //             continue;
        //         }
        //         targetBullet.getPCore().applyGForceFrom(sourceBullet.getPCore());
        //     }
        // }
    }

    private void updateObjects() {
        this.ship.update();
        for (Asteroid asteroid : this.asteroidList) {
            asteroid.update();
        }
        for (Bullet bullet : this.bullets) {
            bullet.update();
        }
    }

    private void handleCollisionBetweenObjects() {
        for (Asteroid sourceAsteroid : this.asteroidList) {
            this.ship.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());

            // NOTE: possible optimization, skip collision handling for secord loop
            for (Asteroid targetAsteroid : this.asteroidList) {
                if (targetAsteroid == sourceAsteroid) {
                    continue;
                }
                targetAsteroid.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
            }

            ArrayList<Bullet> bulletsToBeRemoved = new ArrayList<Bullet>();
            for (Bullet targetBullet : this.bullets) {
                if (targetBullet.getPCore().handleCollisionFrom(sourceAsteroid.getPCore())) {
                    bulletsToBeRemoved.add(targetBullet);
                }
            }

            for (Bullet bullet : bulletsToBeRemoved) {
                this.bullets.remove(bullet);
            }
        }
        for (Bullet sourceBullet : this.bullets) {
            this.ship.getPCore().handleCollisionFrom(sourceBullet.getPCore());

            // NOTE: possible optimization, skip collision handling for secord loop
            // for (Bullet targetBullet : this.bullets) {
            //     if (targetBullet == sourceBullet) {
            //         continue;
            //     }
            //     targetBullet.getPCore().handleCollisionFrom(sourceBullet.getPCore());
            // }
        }
    }

    private void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long tickStartTime = 0;
            long tickDeltaTime = 0;
            long frameStartTime = 0;
            long frameDeltaTime = 0;

            int TPS = 50;
            double tickDelay = 1000000000 / TPS;
            int FPS = 60;
            double frameDelay = 1000000000 / FPS;

            while (this.isRunning) {
                tickDeltaTime = System.nanoTime() - tickStartTime;
                frameDeltaTime = System.nanoTime() - frameStartTime;

                if (frameDeltaTime >= frameDelay) {
                    System.out.printf("FPS: %f\n", 1 / (frameDeltaTime / (double) 1000000000));
                    frameStartTime = System.nanoTime();

                    this.repaint();
                }

                if (tickDeltaTime >= tickDelay) {
                    tickStartTime = System.nanoTime();

                    this.applyGravityBetweenObjects();
                    this.updateObjects();
                    this.handleCollisionBetweenObjects();
                }
            }
        });
    }
}
