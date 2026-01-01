package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Button {
    private Vector2D screenSize;
    private Vector2D position;
    private Vector2D positionOffset;
    private Vector2D size;
    private Image image;
    private Image imagePressed;
    private boolean isBeingPressed;

    public Button(Vector2D screenSize, Vector2D positionOffset, Vector2D size, String imagePath, String imagePressedPath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.size = size;
        this.position = this.screenSize.subtract(this.size).scalarMultiply(0.5).add(positionOffset);

        this.image = Toolkit.getDefaultToolkit().createImage(imagePath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
        this.imagePressed = Toolkit.getDefaultToolkit().createImage(imagePressedPath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.position = new Vector2D(
            (this.screenSize.getX() - size.getX()) / 2 + this.positionOffset.getX(),
            (this.screenSize.getY() - size.getY()) / 2 + this.positionOffset.getY()
        );
        System.out.printf("%d %d\n", (int)this.position.getX(), (int)this.position.getY());
    }

    public boolean wasPressed(Vector2D mousePos) {
        if (mousePos.getX() < this.position.getX() || mousePos.getX() >= this.position.getX() + this.size.getX() ||
            mousePos.getY() < this.position.getY() || mousePos.getY() >= this.position.getY() + this.size.getY()) {
            return false;
        }

        this.isBeingPressed = true;
        // System.out.println("pressed");
        return true;
    }

    public boolean wasReleased(Vector2D mousePos) {
        if (!this.isBeingPressed) {
            return false;
        }

        this.isBeingPressed = false;
        if (mousePos.getX() < this.position.getX() || mousePos.getX() >= this.position.getX() + this.size.getX() ||
            mousePos.getY() < this.position.getY() || mousePos.getY() >= this.position.getY() + this.size.getY()) {
            return false;
        }

        // System.out.println("Released");
        return true;
    }

    public void isBeingPressedOverride(boolean state) {
        this.isBeingPressed = state;
    }

    public void draw(Graphics2D g2d) {
        if (this.isBeingPressed) {
            g2d.drawImage(this.imagePressed, (int)this.position.getX(), (int)this.position.getY(), null);
            return;
        }
        g2d.drawImage(this.image, (int)this.position.getX(), (int)this.position.getY(), null);

    }
}
