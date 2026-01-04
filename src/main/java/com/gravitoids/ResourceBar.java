package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Represents a GUI bar with variable length for displaying resources.
 */
public class ResourceBar {
    private Vector2D screenSize;

    private Vector2D position;
    private Vector2D positionOffset;

    private Vector2D bgSize;
    private Vector2D cellSize;
    private int sizeMultiplier;

    private int horizontalOffset;

    private int length;
    private int currentLength;

    private Image bgImage;
    private Image cellImage;

    /**
     * Creates a new MenuImage.
     * @param screenSize       [Vector2D] Current size of the game window.
     * @param positionOffset   [Vector2D] Relative offset from the bottom left corner of the game window.
     * @param bgSize           [Vector2D] Background image's size.
     * @param cellSize         [Vector2D] Cell image's size.
     * @param sizeMultiplier   [int] Size multiplier for images (and positionOffset).
     * @param horizontalOffset [int] How much should each cell (segment) of the bar be moved relative to the previous one.
     * @param length           [int] Bar's length.
     * @param bgImagePath      [String] Relative path to the background's image.
     * @param cellImagePath    [String] Relative path to the cell's image.
     */
    public ResourceBar(Vector2D screenSize, Vector2D positionOffset, Vector2D bgSize, Vector2D cellSize, int sizeMultiplier, int horizontalOffset, int length, String bgImagePath, String cellImagePath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.bgSize = bgSize;
        this.cellSize = cellSize;
        this.sizeMultiplier = sizeMultiplier;
        this.horizontalOffset = horizontalOffset;
        this.length = length;
        this.currentLength = length;
        this.calculatePosition();
        this.bgImage = Toolkit.getDefaultToolkit().createImage(bgImagePath).getScaledInstance(
            (int)this.bgSize.getX() * sizeMultiplier,
            (int)this.bgSize.getY() * sizeMultiplier,
            0
        );
        this.cellImage = Toolkit.getDefaultToolkit().createImage(cellImagePath).getScaledInstance(
            (int)this.cellSize.getX() * sizeMultiplier,
            (int)this.cellSize.getY() * sizeMultiplier,
            0
        );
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
     * Updates the currentLength.
     * @param value [int] The new length.
     */
    public void update(int length) {
        this.currentLength = length;
    }

    /**
     * Draws the bar.
     * @param g2d [Graphics2D] Graphics context that the bar is drawn on.
     */
    public void draw(Graphics2D g2d) {
        for (int i = 0; i < this.length; ++i) {
            int bgPosX = (int)(this.position.getX() + i * (this.bgSize.getX() + this.horizontalOffset) * this.sizeMultiplier );
            int bgPosY = (int)this.position.getY();
            g2d.drawImage(this.bgImage, bgPosX, bgPosY, null);
        }
        for (int i = 0; i < this.currentLength; ++i) {
            int cellPosX = (int)(this.position.getX() + ((this.bgSize.getY() - this.cellSize.getY()) / 2 + i * (this.bgSize.getX() + this.horizontalOffset)) * this.sizeMultiplier);
            int cellPosY = (int)(this.position.getY() + (this.bgSize.getY() - this.cellSize.getY()) / 2 * this.sizeMultiplier);
            g2d.drawImage(this.cellImage, cellPosX, cellPosY, null);
        }
    }

    /**
     * Calculates the position.
     * Used when the button is created and after screenSize changes.
     */
    private void calculatePosition() {
        this.position = new Vector2D(
            this.positionOffset.getX() * this.sizeMultiplier,
            this.screenSize.getY() + (this.positionOffset.getY() - this.bgSize.getY()) * this.sizeMultiplier
        );
    }
}
