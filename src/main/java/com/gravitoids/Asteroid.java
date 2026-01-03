package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Asteroid, created by the Asteroid spawner.
 */
public class Asteroid {
    private int previousHealth;

    private PCore pCore;

    private static Image asteroidImage1 = Toolkit.getDefaultToolkit().createImage("src/sprites/asteroid1.png");
    private static Image asteroidImage2 = Toolkit.getDefaultToolkit().createImage("src/sprites/asteroid2.png");
    private static Image asteroidImage3 = Toolkit.getDefaultToolkit().createImage("src/sprites/asteroid3.png");
    private Image asteroidImg;

    private int[] asteroidSizesArr;

    /**
     * Creates a new Asteroid.
     * @param pCore [PCore] The asteroids pCore.
     */
    public Asteroid(PCore pCore, int[] asteroidSizesArr) {
        this.pCore = pCore;
        this.asteroidSizesArr = asteroidSizesArr;

        this.updateSize();
        this.previousHealth = this.pCore.getHealth();
    }

    /**
     * Gets the pCore.
     * @return [PCore] Asteroid's pCore.
     */
    public PCore getPCore() {
        return this.pCore;
    }

    /**
     * Calls pCore's updateScreenSize method.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.pCore.updateScreenSize(screenSize);
    }

    /**
     * Called on each tick, updates it's size if it needs to and tell's it's pCore to move.
     */
    public void update() {
        this.updateSize();

        this.pCore.move();
    }

    /**
     * Draws it's asteroidImage to the g2d.
     * @param g2d [Graphics2D] Graphics context on which it draws.
     */
    public void draw(Graphics2D g2d) {
        int drawX = (int)(this.pCore.getPosition().getX() - this.pCore.getRadius());
        int drawY = (int)(this.pCore.getPosition().getY() - this.pCore.getRadius());
        g2d.drawImage(this.asteroidImg, drawX, drawY, null);
    }

    // BUG: wrong size for the smallest asteroid
    private void updateSize() {
        if (this.pCore.getHealth() == this.previousHealth || this.pCore.isDead()) {
            return;
        }

        int health = (int)this.pCore.getHealth();
        this.previousHealth = health;

        int size = this.asteroidSizesArr[health - 1];
        this.pCore.setRadius(size);
        this.pCore.setMass(size ^ 2);
        int diameter = (int)this.pCore.getRadius() * 2;
        switch (this.pCore.getHealth()) {
            case 1: {
                this.asteroidImg = this.asteroidImage1.getScaledInstance(diameter, diameter, 0);
                break;
            } case 2: {
                this.asteroidImg = this.asteroidImage2.getScaledInstance(diameter, diameter, 0);
                break;
            } case 3: {
                this.asteroidImg = this.asteroidImage3.getScaledInstance(diameter, diameter, 0);
                break;
            }
        }
    }
}
