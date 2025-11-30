package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Color;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Bullet {
    private PCore pCore;
    private Color color;
    private Dimension dimension;

    public Bullet(PCore pCore, Dimension dimension, Color color) {
        this.pCore = pCore;
        this.dimension = dimension;
        this.color = color;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void update() {
        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        int x = (int) (this.pCore.getPosition().getX() - this.pCore.getRadius());
        int y = (int) (this.pCore.getPosition().getY() - this.pCore.getRadius());
        int diameter = (int) this.pCore.getRadius()*2;
        g2d.setColor(this.color);
        g2d.fillRect(x, y, this.dimension.width, this.dimension.height);
    }
}
