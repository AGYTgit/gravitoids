package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Bullet {
    private PCore pCore;
    private static int imageDiameter = 32;
    private static Image bulletImg = Toolkit.getDefaultToolkit().createImage("src/sprites/bullet.png").getScaledInstance(imageDiameter, imageDiameter, 0);

    public Bullet(PCore pCore) {
        this.pCore = pCore;

        if (this.pCore.getRadius() * 2 != this.imageDiameter) {
            this.imageDiameter = (int)this.pCore.getRadius() * 2;
            this.bulletImg = this.bulletImg.getScaledInstance(this.imageDiameter, this.imageDiameter, 0);
        }
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.pCore.updateScreenSize(screenSize);
    }

    public void update() {
        this.pCore.move();
    }

    public void draw(Graphics2D g2d) {
        int drawX = (int)(this.pCore.getPosition().getX() - this.imageDiameter / 2);
        int drawY = (int)(this.pCore.getPosition().getY() - this.imageDiameter / 2);
        g2d.drawImage(this.bulletImg, drawX, drawY, null);
    }
}
