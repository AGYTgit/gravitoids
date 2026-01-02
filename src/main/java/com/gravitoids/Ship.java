package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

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

    public PCore getPCore() {
        return this.pCore;
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.pCore.updateScreenSize(screenSize);
        this.weapon.updateScreenSize(screenSize);
        this.hpBar.updateScreenSize(screenSize);
        this.ammoBar.updateScreenSize(screenSize);
    }

    public void setShooting(boolean state) {
        this.isShooting = state;
    }

    public void setThrusting(boolean state) {
        this.thrustOn = state;
    }

    public void setBraking(boolean state) {
        this.brakeOn = state;
    }

    public void setRotatingCW(boolean state) {
        if (state) {
            this.rotatingCCW = false;
        }
        this.rotatingCW = state;
    }

    public void setRotatingCCW(boolean state) {
        if (state) {
            this.rotatingCW = false;
        }
        this.rotatingCCW = state;
    }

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

        this.weapon.update();

        this.pCore.move();

        this.hpBar.update(this.pCore.getHealth());
        this.ammoBar.update(this.weapon.getAmmo());
    }

    public void draw(Graphics2D g2d) {
        AffineTransform originalTransform = g2d.getTransform();

        double centerX = this.pCore.getPosition().getX();
        double centerY = this.pCore.getPosition().getY();

        int drawX = (int)(-this.size.getX() / 2.0);
        int drawY = (int)(-this.size.getY() / 2.0);

        g2d.translate(centerX, centerY);

        g2d.rotate(Math.toRadians(this.rotation + 90));

        g2d.drawImage(this.shipImg, drawX, drawY, null);

        g2d.setTransform(originalTransform);

        this.hpBar.draw(g2d);
        this.ammoBar.draw(g2d);
    }

    private void createWeapon() {
        this.weapon = new Weapon(
            this.screenSize,     // screenSize
            new Vector2D(0, 0),  // positionOffset
            10,                  // damage
            10,                  // firerate
            10,                  // maxAmma
            2,                   // bulletRadius
            this.bulletList      // bulletList
        );
    }

    private void createHpBar() {
        this.hpBar = new ResourceBar(
            this.screenSize,                                         // screenSize
            new Vector2D(3, (-1) * 3),                               // positionOffset
            new Vector2D(10, 10),                                    // size
            new Vector2D(8, 8),                                      // cellSize
            3,                                                       // sizeMultiplier
            0,                                                       // horizontalOffset
            this.pCore.getHealth(),                                  // length
            "src/sprites/hpBar/bg10x10.png",                         // bgImagePath
            "src/sprites/hpBar/hpCell8x8.png"                        // cellImagePath
        );
    }

    private void createAmmoBar() {
        this.ammoBar = new ResourceBar(
            this.screenSize,                                         // screenSize
            new Vector2D(3, (-1) * (3 + 11)),                        // positionOffset
            new Vector2D(10, 10),                                    // size
            new Vector2D(8, 8),                                      // cellSize
            3,                                                       // sizeMultiplier
            0,                                                       // horizontalOffset
            this.weapon.getAmmo(),                                   // length
            "src/sprites/hpBar/bg10x10.png",                         // bgImagePath
            "src/sprites/hpBar/hpCell8x8.png"                        // cellImagePath
        );
    }

    private void shoot() {
        this.weapon.shoot(this.pCore, this.rotation);
    }

    private void thrustForward() {
        Vector2D directionVec = new Vector2D(
            Math.cos(Math.toRadians(this.rotation)),
            Math.sin(Math.toRadians(this.rotation))
        );

        Vector2D velocity = directionVec.scalarMultiply(this.thrustStrength);

        this.pCore.addVelocity(velocity);
    }

    private void rotateCW() {
        this.rotation += 5;
    }

    private void rotateCCW() {
        this.rotation -= 5;
    }
}
