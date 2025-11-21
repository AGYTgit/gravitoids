package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Color;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Ship {
    private PCore pCore;
    private Color color;
    private double thrustStrength;
    private double rotation;

    public Ship(PCore pCore, Color color, double thrustStrength, double rotation) {
        this.pCore = pCore;
        this.color = color;
        this.thrustStrength = thrustStrength;
        this.rotation = rotation;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void move() {
        this.pCore.move();
    }

    public void applyGForceFrom(PCore pCore) {
        this.pCore.applyGForceFrom(pCore);
    }

    public void handleCollisionFrom(PCore pCore) {
        this.pCore.handleCollisionFrom(pCore);
    }

    public void draw(Graphics2D g2d) {
        int x = (int) (this.pCore.getPosition().getX() - this.pCore.getRadius());
        int y = (int) (this.pCore.getPosition().getY() - this.pCore.getRadius());
        int diameter = (int) this.pCore.getRadius()*2;
        g2d.setColor(this.color);
        g2d.fillOval(x, y, diameter, diameter);
    }

    public void thrustForward() {
        this.pCore.setVelocity(new Vector2D(this.thrustStrength, this.thrustStrength));
    }

    public void rotateCW() {
        this.rotation++;
    }

    public void rotateCCW() {
        this.rotation--;
    }
}
