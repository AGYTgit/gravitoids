package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import java.util.List;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Ship {
    private PCore pCore;
    private double thrustStrength;
    private int rotation;
    private Dimension dimension;
    private boolean isShooting = false;
    private boolean thrustOn = false;
    private boolean brakeOn = false;
    private boolean rotatingCW = false;
    private boolean rotatingCCW = false;
    private Weapon weapon;
    private List<Bullet> bulletList;
    private static Image shipImg = Toolkit.getDefaultToolkit().createImage("src/sprites/ship.png");;

    public Ship(PCore pCore, Dimension dimension, int rotation, double thrustStrength, List<Bullet> bulletList) {
        this.pCore = pCore;
        this.dimension = dimension;
        this.rotation = rotation;
        this.thrustStrength = thrustStrength;
        this.bulletList = bulletList;
        this.weapon = new Weapon(new Vector2D(0,0), 10, 10, 10, new Dimension(4,4), this.bulletList);
        this.shipImg = this.shipImg.getScaledInstance(this.dimension.width, this.dimension.height, 0);
    }

    public PCore getPCore() {
        return this.pCore;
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
            // this.isShooting = false;
        }

        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        // AffineTransform originalTransform = g2d.getTransform();
        //
        // double centerX = this.pCore.getPosition().getX();
        // double centerY = this.pCore.getPosition().getY();
        //
        // int drawX = (int) (-this.dimension.width / 2.0);
        // int drawY = (int) (-this.dimension.height / 2.0);
        //
        // g2d.translate(centerX, centerY);
        //
        // g2d.rotate(Math.toRadians(this.rotation));
        //
        // g2d.setColor(this.color);
        // g2d.fillRect(drawX, drawY, this.dimension.width, this.dimension.height);
        //
        // g2d.setTransform(originalTransform);

        AffineTransform originalTransform = g2d.getTransform();

        double centerX = this.pCore.getPosition().getX();
        double centerY = this.pCore.getPosition().getY();

        int drawX = (int) (-this.dimension.width / 2.0);
        int drawY = (int) (-this.dimension.height / 2.0);

        g2d.translate(centerX, centerY);

        g2d.rotate(Math.toRadians(this.rotation + 90));

        g2d.drawImage(this.shipImg, drawX, drawY, null);

        g2d.setTransform(originalTransform);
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
        if (state == true) {
            this.rotatingCCW = false;
        }
        this.rotatingCW = state;
    }

    public void setRotatingCCW(boolean state) {
        if (state == true) {
            this.rotatingCW = false;
        }
        this.rotatingCCW = state;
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
