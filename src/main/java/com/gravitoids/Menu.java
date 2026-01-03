package com.gravitoids;

import java.awt.Graphics2D;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Represents a GUI menu, with it's own buttons, images and with methods for handling mouse and keyboard input.
 */
public class Menu {
    private ArrayList<Button> buttonList = new ArrayList<Button>();
    private ArrayList<MenuImage> imageList = new ArrayList<MenuImage>();
    private boolean isVisible = false;
    private int pressedButtonIndex = -1;

    /**
     * Gets the visibility state.
     * @return [boolean] The visibility state.
     */
    public boolean getVisibility() {
        return this.isVisible;
    }

    /**
     * Sets the visibility state.
     * @param state [boolean] The new visibility state.
     */
    public void setVisibility(boolean state) {
        this.isVisible = state;
    }

    /**
     * Updates screenSize and tells it's buttons and images to recalculate their position.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        for (int i = 0; i < this.buttonList.size() && this.buttonList.get(i) != null; ++i) {
            this.buttonList.get(i).updateScreenSize(screenSize);
        }
        for (int i = 0; i < this.imageList.size() && this.imageList.get(i) != null; ++i) {
            this.imageList.get(i).updateScreenSize(screenSize);
        }
    }

    /**
     * Adds a button to the buttonList attribute.
     * @param button [Button] The button to be added.
     */
    public void addButton(Button button) {
        this.buttonList.add(button);
    }

    /**
     * Adds an image to the imageList attribute.
     * @param image [MenuImage] The image to be added.
     */
    public void addImage(MenuImage image) {
        this.imageList.add(image);
    }

    /**
     * Using the mousePos checks whether any button was pressed.
     * @param mousePos [Vector2D] Mouse position at the time of the button press.
     */
    public void checkForButtonPress(Vector2D mousePos) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size(); ++i) {
            if (this.buttonList.get(i).wasPressed(mousePos)) {
                return;
            }
        }
    }

    /**
     * Using the mousePos checks whether any button was clicked (pressed and released), if yes, sets the pressedButtonIndex attribute to the clicked button's index.
     * @param mousePos [Vector2D] Mouse position at the time of the button release.
     */
    public void checkForButtonRelease(Vector2D mousePos) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size(); ++i) {
            if (this.buttonList.get(i).wasReleased(mousePos)) {
                this.pressedButtonIndex = i;
                return;
            }
        }
    }

    /**
     * Presses a button at a specified index.
     * @param index [int] Index for which button should be pressed.
     */
    public void pressButtonAt(int index) {
        if (index >= this.buttonList.size()) {
            return;
        }

        this.buttonList.get(index).isBeingPressedOverride(true);
    }

    /**
     * Releases a button at a specified index and sets the pressedButtonIndex attribute to that index.
     * @param index [int] Index for which button should be released.
     */
    public void releaseButtonAt(int index) {
        if (index >= this.buttonList.size()) {
            return;
        }

        this.buttonList.get(index).isBeingPressedOverride(false);
        this.pressedButtonIndex = index;
    }

    /**
     * Gets the pressedButtonIndex and resets it to -1 (default, no pressed button).
     * @return [int] Index of the pressed button.
     */
    public int getAndResetPressedButtonIndex() {
        int temp = this.pressedButtonIndex;
        this.pressedButtonIndex = -1;
        return temp;
    }

    /**
     * If visible, tells it's buttons and images to draw themselves.
     * @param g2d [Graphics2D] Graphics context passed to the button's and image's draw methods.
     */
    public void draw(Graphics2D g2d) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size() && this.buttonList.get(i) != null; ++i) {
            this.buttonList.get(i).draw(g2d);
        }

        for (int i = 0; i < this.imageList.size() && this.imageList.get(i) != null; ++i) {
            this.imageList.get(i).draw(g2d);
        }
    }
}
