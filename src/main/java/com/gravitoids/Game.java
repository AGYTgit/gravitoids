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

public class Game extends JPanel implements ActionListener {
    private static final int DELAY = 20;
    private final Timer gameTimer;

    private Ship ship;
    private ArrayList<Bullet> bullets = new ArrayList<Bullet>();
    private final ArrayList<Asteroid> asteroidList = new ArrayList<Asteroid>();

    public Game() {
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new GameKeyAdapter(this));

        gameTimer = new Timer(DELAY, this);

        this.ship = new Ship(new PCore(new Vector2D(390,390), new Vector2D(0,0), 200, 8, true), Color.WHITE, new Dimension(16, 8), 270, 0.2, this.bullets);

        this.asteroidList.add(new Asteroid(new PCore(new Vector2D(250,370), new Vector2D(0,0), 500, 24, false), Color.RED));
        // this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,570), new Vector2D(0,0), 16, 16, true), Color.CYAN));
        // this.asteroidList.add(new Asteroid(new PCore(new Vector2D(570,170), new Vector2D(0,0), 16, 16, true), Color.CYAN));
    }

    public void start() {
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

        for (Bullet bullet : this.bullets) {
            bullet.draw(g2d);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // apply gravitational forces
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

        // move
        this.ship.move();
        for (Asteroid asteroid : this.asteroidList) {
            asteroid.move();
        }
        for (Bullet bullet : this.bullets) {
            bullet.move();
        }

        // handle collisions
        for (Asteroid sourceAsteroid : this.asteroidList) {
            this.ship.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());

            // NOTE: possible optimization, skip collision handling for secord loop
            for (Asteroid targetAsteroid : this.asteroidList) {
                if (targetAsteroid == sourceAsteroid) {
                    continue;
                }
                targetAsteroid.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
            }

            for (Bullet targetBullet : this.bullets) {
                targetBullet.getPCore().handleCollisionFrom(sourceAsteroid.getPCore());
            }
        }
        for (Bullet sourceBullet : this.bullets) {
            this.ship.getPCore().handleCollisionFrom(sourceBullet.getPCore());

            // NOTE: possible optimization, skip collision handling for secord loop
            for (Bullet targetBullet : this.bullets) {
                if (targetBullet == sourceBullet) {
                    continue;
                }
                targetBullet.getPCore().handleCollisionFrom(sourceBullet.getPCore());
            }
        }

        repaint();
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
}
