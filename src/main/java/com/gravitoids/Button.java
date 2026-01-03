package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Represents a GUI button, used in class Menu, that handles both mouse and keyboard interaction.
 */
public class Button {
    private Vector2D screenSize;
    private Vector2D position;
    private Vector2D positionOffset;
    private Vector2D size;
    private Image image;
    private Image imagePressed;
    private boolean isBeingPressed;

    /**
     * Creates a new Button.
     * @param screenSize       [Vector2D] Current size of the game window.
     * @param positionOffset   [Vector2D] Relative offset from the center of the game window.
     * @param size             [Vector2D] Button's size (both the image and the clickable area).
     * @param imagePath        [String] Relative path to the image that is used for the button in non-pressed state.
     * @param imagePressedPath [String] Relative path to the image that is used for the button in pressed state.
     */
    public Button(Vector2D screenSize, Vector2D positionOffset, Vector2D size, String imagePath, String imagePressedPath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.size = size;
        this.calculatePosition();

        this.image = Toolkit.getDefaultToolkit().createImage(imagePath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
        this.imagePressed = Toolkit.getDefaultToolkit().createImage(imagePressedPath).getScaledInstance((int)this.size.getX(), (int)this.size.getY(), 0);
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
     * Checks if a mouse press happened in the clickable area, if yes, sets isBeingPressed to true.
     * @param mousePos [Vector2D] Mouse position at the time of the button press.
     * @return         [boolean] Whether the button was pressed.
     */
    public boolean wasPressed(Vector2D mousePos) {
        if (mousePos.getX() < this.position.getX() || mousePos.getX() >= this.position.getX() + this.size.getX() ||
            mousePos.getY() < this.position.getY() || mousePos.getY() >= this.position.getY() + this.size.getY()) {
            return false;
        }

        this.isBeingPressed = true;
        return true;
    }

    /**
     * Checks if a mouse release happened in the clickable area and if isBeingPressed is true, if yes, set isBeingPressed to false.
     * @param mousePos [Vector2D] Mouse position at the time of the button release.
     * @return         [boolean] Whether the button was released while isBeingPressed is true.
     */
    public boolean wasReleased(Vector2D mousePos) {
        if (!this.isBeingPressed) {
            return false;
        }

        this.isBeingPressed = false;
        if (mousePos.getX() < this.position.getX() || mousePos.getX() >= this.position.getX() + this.size.getX() ||
            mousePos.getY() < this.position.getY() || mousePos.getY() >= this.position.getY() + this.size.getY()) {
            return false;
        }

        return true;
    }

    /**
     * Manually sets the isBeingPresset.
     * @param state [boolean] The new state for isBeingPressed.
     */
    public void isBeingPressedOverride(boolean state) {
        this.isBeingPressed = state;
    }

    /**
     * Draws the appropriate image based on the isBeingPressed attribute.
     * @param g2d [Graphics2D] Graphics context that the button is drawn on.
     */
    public void draw(Graphics2D g2d) {
        if (this.isBeingPressed) {
            g2d.drawImage(this.imagePressed, (int)this.position.getX(), (int)this.position.getY(), null);
            return;
        }
        g2d.drawImage(this.image, (int)this.position.getX(), (int)this.position.getY(), null);
    }

    /**
     * Calculates the position.
     * Used when the button is created and after screenSize changes.
     */
    private void calculatePosition() {
        this.position = this.screenSize.subtract(this.size).scalarMultiply(0.5).add(this.positionOffset);
    }
}
