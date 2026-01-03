package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Represents a GUI image, used in class Menu.
 */
public class MenuImage {
    private Vector2D screenSize;
    private Vector2D position;
    private Vector2D positionOffset;
    private Vector2D size;
    private Image image;

    /**
     * Creates a new MenuImage.
     * @param screenSize     [Vector2D] Current size of the game window.
     * @param positionOffset [Vector2D] Relative offset from the center of the game window.
     * @param size           [Vector2D] Image's size.
     * @param imagePath      [String] Relative path to the image.
     */
    public MenuImage(Vector2D screenSize, Vector2D positionOffset, Vector2D size, String imagePath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.size = size;
        this.calculatePosition();

        this.image = Toolkit.getDefaultToolkit().createImage(imagePath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
    }

    /**
     * Updates screenSize and recalculates the position.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.calculatePosition();
    }

    /**
     * Draws the image.
     * @param g2d [Graphics2D] Graphics context that the image is drawn on.
     */
    public void draw(Graphics2D g2d) {
        g2d.drawImage(this.image, (int)this.position.getX(), (int)this.position.getY(), null);
    }

    /**
     * Calculates the position.
     * Used when the image is created and after screenSize changes.
     */
    private void calculatePosition() {
        this.position = this.screenSize.subtract(this.size).scalarMultiply(0.5).add(this.positionOffset);
    }
}
