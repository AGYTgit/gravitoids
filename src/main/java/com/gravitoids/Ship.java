package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.geom.AffineTransform;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Ship {
    private PCore pCore;
    private Color color;
    private double thrustStrength;
    private double rotation;
    private Dimension dimension;

    public Ship(PCore pCore, Color color, Dimension dimension, double rotation, double thrustStrength) {
        this.pCore = pCore;
        this.color = color;
        this.dimension = dimension;
        this.rotation = rotation;
        this.thrustStrength = thrustStrength;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void move() {
        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        AffineTransform originalTransform = g2d.getTransform();

        double centerX = this.pCore.getPosition().getX();
        double centerY = this.pCore.getPosition().getY();

        int drawX = (int) (-this.dimension.width / 2.0);
        int drawY = (int) (-this.dimension.height / 2.0);

        g2d.translate(centerX, centerY);

        g2d.rotate(Math.toRadians(this.rotation));

        g2d.setColor(this.color);
        g2d.fillRect(drawX, drawY, this.dimension.width, this.dimension.height);

        g2d.setTransform(originalTransform);
    }

    public void thrustForward() {
        this.pCore.setVelocity(new Vector2D(this.thrustStrength, this.thrustStrength));
    }

    public void rotateCW() {
        this.rotation -= 0.1;
    }

    public void rotateCCW() {
        this.rotation += 0.1;
    }
}
