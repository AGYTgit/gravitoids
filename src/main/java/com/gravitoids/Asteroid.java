package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Color;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Asteroid {
    private GCore gCore;
    private Color color;

    public Asteroid(GCore gCore, Color color) {
        this.gCore = gCore;
        this.color = color;
    }

    public GCore getGCore() {
        return this.gCore;
    }

    public void move() {
        this.gCore.move();
    }

    public void applyGForceFrom(GCore gCore) {
        this.gCore.applyGForceFrom(gCore);
    }

    public void handleCollisionFrom(GCore gCore) {
        this.gCore.handleCollisionFrom(gCore);
    }

    public void draw(Graphics2D g2d) {
        g2d.setColor(this.color);
        g2d.fillOval((int) (this.gCore.getPosition().getX() - this.gCore.getRadius()/2), (int) (this.gCore.getPosition().getY() - this.gCore.getRadius()/2), (int) this.gCore.getRadius(), (int) this.gCore.getRadius());
    }
}
