package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class MenuImage {
    private Vector2D screenSize;
    private Vector2D position;
    private Vector2D positionOffset;
    private Vector2D size;
    private Image image;

    public MenuImage(Vector2D screenSize, Vector2D positionOffset, Vector2D size, String imagePath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.size = size;
        this.position = this.screenSize.subtract(this.size).scalarMultiply(0.5).add(this.positionOffset);

        this.image = Toolkit.getDefaultToolkit().createImage(imagePath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.position = this.screenSize.subtract(this.size).scalarMultiply(0.5).add(this.positionOffset);
    }

    public void draw(Graphics2D g2d) {
        g2d.drawImage(this.image, (int)this.position.getX(), (int)this.position.getY(), null);
    }
}
