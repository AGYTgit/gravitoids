package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Bullet {
    private PCore pCore;
    private Dimension dimension;
    private static Image bulletImg = Toolkit.getDefaultToolkit().createImage("src/sprites/bullet.png");;

    public Bullet(PCore pCore, Dimension dimension) {
        this.pCore = pCore;
        this.dimension = dimension;

        if (this.pCore.getRadius() < 16) {
            this.bulletImg = this.bulletImg.getScaledInstance(this.dimension.width, this.dimension.height, 0);
            return;
        }

        this.bulletImg = this.bulletImg.getScaledInstance(this.dimension.width, this.dimension.height, 0);
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void update() {
        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        int drawX = (int) (this.pCore.getPosition().getX() - this.pCore.getRadius());
        int drawY = (int) (this.pCore.getPosition().getY() - this.pCore.getRadius());
        g2d.drawImage(this.bulletImg, drawX, drawY, null);
    }
}
