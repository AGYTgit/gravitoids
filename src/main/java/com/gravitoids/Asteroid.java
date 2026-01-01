package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Asteroid {
    private PCore pCore;
    private static Image asteroid1Img = Toolkit.getDefaultToolkit().createImage("src/sprites/asteroid1.png");
    private static Image asteroid2Img = Toolkit.getDefaultToolkit().createImage("src/sprites/asteroid2.png");
    private Image asteroidImg;

    public Asteroid(PCore pCore) {
        this.pCore = pCore;

        int radius2 = (int)this.pCore.getRadius() * 2;

        if (this.pCore.getRadius() < 16) {
            this.asteroidImg = this.asteroid2Img.getScaledInstance(radius2, radius2, 0);
            return;
        }

        this.asteroidImg = this.asteroid1Img.getScaledInstance(radius2, radius2, 0);
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.pCore.updateScreenSize(screenSize);
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void update() {
        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        int drawX = (int)(this.pCore.getPosition().getX() - this.pCore.getRadius());
        int drawY = (int)(this.pCore.getPosition().getY() - this.pCore.getRadius());
        g2d.drawImage(this.asteroidImg, drawX, drawY, null);
    }
}
