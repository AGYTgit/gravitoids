package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Ship cotrolled by the player.
 */
public class Ship {
    private Vector2D screenSize;

    private PCore pCore;
    private double thrustStrength;
    private int rotation;
    private Vector2D size;
    private boolean isShooting = false;
    private boolean thrustOn = false;
    private boolean brakeOn = false;
    private boolean rotatingCW = false;
    private boolean rotatingCCW = false;
    private Weapon weapon;
    private ArrayList<Bullet> bulletList;
    private static Image shipImg = Toolkit.getDefaultToolkit().createImage("src/sprites/ship.png");

    private ResourceBar hpBar;
    private ResourceBar ammoBar;

    /**
     * Creates a new Ship.
     * @param screenSize     [Vector2D] Current size of the game window.
     * @param pCore          [PCore] The ship's pCore.
     * @param size           [Vector2D] The ship's size, image only.
     * @param rotation       [int] The ship's current rotation (in degrees).
     * @param thrustStrength [double] The ship's thrust strength.
     */
    public Ship(Vector2D screenSize, PCore pCore, Vector2D size, int rotation, double thrustStrength, ArrayList<Bullet> bulletList) {
        this.screenSize = screenSize;
        this.pCore = pCore;
        this.size = size;
        this.rotation = rotation;
        this.thrustStrength = thrustStrength;
        this.bulletList = bulletList;
        this.shipImg = this.shipImg.getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);

        this.createWeapon();
        this.createHpBar();
        this.createAmmoBar();
    }


    /**
     * Gets the ship's pCore.
     * @return [PCore] The ship's pCore.
     */
    public PCore getPCore() {
        return this.pCore;
    }

    /**
     * Updates screenSize and tells it's pCore, weapon, hpBar and ammoBar to update their's screenSize.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.pCore.updateScreenSize(screenSize);
        this.weapon.updateScreenSize(screenSize);
        this.hpBar.updateScreenSize(screenSize);
        this.ammoBar.updateScreenSize(screenSize);
    }

    /**
     * Sets the isShooting state.
     * @param state [boolean] The new isShooting state.
     */
    public void setShooting(boolean state) {
        this.isShooting = state;
    }

    /**
     * Sets the thrustOn state.
     * @param state [boolean] The new thrustOn state.
     */
    public void setThrusting(boolean state) {
        this.thrustOn = state;
    }

    /**
     * Sets the brakeOn state.
     * @param state [boolean] The new brakeOn state.
     */
    public void setBraking(boolean state) {
        this.brakeOn = state;
    }

    /**
     * Sets the rotatingCW state, if state is true, set rotatingCCW to false.
     * @param state [boolean] The new rotatingCW state.
     */
    public void setRotatingCW(boolean state) {
        if (state) {
            this.rotatingCCW = false;
        }
        this.rotatingCW = state;
    }

    /**
     * Sets the rotatingCCW state, if state is true, set rotatingCW to false.
     * @param state [boolean] The new rotatingCCW state.
     */
    public void setRotatingCCW(boolean state) {
        if (state) {
            this.rotatingCW = false;
        }
        this.rotatingCCW = state;
    }

    /**
     * Updates the ship - moving, rotating, braking and shooting, also tells it's pCore, weapon, hpBar and ammoBar to update, callod on each tick.
     */
    public void update() {
        if (this.thrustOn) {
            this.thrustForward();
        }

        if (this.rotatingCW) {
            this.rotateCW();
        } else if (this.rotatingCCW) {
            this.rotateCCW();
        }

        if (this.brakeOn) {
            this.pCore.applyDrag(0.05);
        }

        if (this.isShooting) {
            this.shoot();
            this.isShooting = false;
        }

        this.pCore.move();

        this.weapon.update();

        this.hpBar.update(this.pCore.getHealth());
        this.ammoBar.update(this.weapon.getAmmo());
    }

    /**
     * Draws the ship and tells the hpBar and ammoBar to draw themselves.
     * AI was used in this method for the part marked by the commend.
     * Source: gemini.google.com
     * @param g2d [Graphics2D] Graphics context on which the ship is drawn, also passed down to the hpBar and ammoBar draw methods.
     */
    public void draw(Graphics2D g2d) {
        // --- This logic for rotating the g2d, drawing to it and resetting it is created AI ---  
        AffineTransform originalTransform = g2d.getTransform();

        double centerX = this.pCore.getPosition().getX();
        double centerY = this.pCore.getPosition().getY();

        int drawX = (int)(-this.size.getX() / 2.0);
        int drawY = (int)(-this.size.getY() / 2.0);

        g2d.translate(centerX, centerY);

        g2d.rotate(Math.toRadians(this.rotation + 90));

        g2d.drawImage(this.shipImg, drawX, drawY, null);

        g2d.setTransform(originalTransform);
        // --- end ---

        this.hpBar.draw(g2d);
        this.ammoBar.draw(g2d);
    }

    /**
     * Creates a new Weapon.
     */
    private void createWeapon() {
        this.weapon = new Weapon(
            this.screenSize,  // screenSize
            10,               // damage
            10,               // firerate
            10,               // maxAmma
            2,                // bulletRadius
            this.bulletList   // bulletList
        );
    }

    /**
     * Creates a new ResourceBar for hpBar.
     */
    private void createHpBar() {
        this.hpBar = new ResourceBar(
            this.screenSize,                   // screenSize
            new Vector2D(3, (-1) * (3 + 11)),  // positionOffset
            new Vector2D(10, 10),              // size
            new Vector2D(8, 8),                // cellSize
            3,                                 // sizeMultiplier
            0,                                 // horizontalOffset
            this.pCore.getHealth(),            // length
            "src/sprites/hpBar/bg10x10.png",   // bgImagePath
            "src/sprites/hpBar/hpCell8x8.png"  // cellImagePath
        );
    }

    /**
     * Creates a new ResourceBar for ammoBar.
     */
    private void createAmmoBar() {
        this.ammoBar = new ResourceBar(
            this.screenSize,                       // screenSize
            new Vector2D(3, (-1) * 3),      // positionOffset
            new Vector2D(10, 10),                  // size
            new Vector2D(8, 8),                    // cellSize
            3,                                     // sizeMultiplier
            0,                                     // horizontalOffset
            this.weapon.getAmmo(),                 // length
            "src/sprites/ammoBar/bg10x10.png",     // bgImagePath
            "src/sprites/ammoBar/ammoCell8x8.png"  // cellImagePath
        );
    }

    /**
     * Tells it's weapon to shoot.
     */
    private void shoot() {
        this.weapon.shoot(this.pCore, this.rotation);
    }

    /**
     * Calculates the velocity based on the ship's rotation and tells pCore to add it to it's velocity.
     */
    private void thrustForward() {
        Vector2D directionVec = new Vector2D(
            Math.cos(Math.toRadians(this.rotation)),
            Math.sin(Math.toRadians(this.rotation))
        );

        Vector2D velocity = directionVec.scalarMultiply(this.thrustStrength);

        this.pCore.addVelocity(velocity);
    }

    /**
     * Rotates the ship clockwise by 5 degrees.
     */
    private void rotateCW() {
        this.rotation += 5;
    }

    /**
     * Rotates the ship counterclockwise by 5 degrees.
     */
    private void rotateCCW() {
        this.rotation -= 5;
    }
}
