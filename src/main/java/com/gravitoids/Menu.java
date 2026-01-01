package com.gravitoids;

import java.awt.Graphics2D;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Menu {
    private ArrayList<Button> buttonList = new ArrayList<Button>();
    private boolean isVisible = false;
    private int pressedButtonIndex = -1;

    public void setVisibility(boolean state) {
        this.isVisible = state;
    }

    public void updateScreenSize(Vector2D screenSize) {
        for (int i = 0; i < this.buttonList.size() && this.buttonList.get(i) != null; ++i) {
            this.buttonList.get(i).updateScreenSize(screenSize);
        }
    }

    public boolean getVisibility() {
        return this.isVisible;
    }

    public void addButton(Button button) {
        this.buttonList.add(button);
    }

    public void setPressedButtonIndex(Vector2D mousePos) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size(); ++i) {
            if (this.buttonList.get(i).wasPressed(mousePos)) {
                return;
            }
        }
    }

    public void setReleasedButtonIndex(Vector2D mousePos) {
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

    public void pressButtonAt(int index) {
        if (index >= this.buttonList.size()) {
            return;
        }

        this.buttonList.get(index).isBeingPressedOverride(true);
        System.out.printf("press\n");
    }

    public void releaseButtonAt(int index) {
        if (index >= this.buttonList.size()) {
            return;
        }

        this.buttonList.get(index).isBeingPressedOverride(false);
        this.pressedButtonIndex = index;

        System.out.printf("release\n");
    }

    public int getAndResetPressedButtonIndex() {
        int temp = this.pressedButtonIndex;
        this.pressedButtonIndex = -1;
        return temp;
    }

    public void draw(Graphics2D g2d) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size() && this.buttonList.get(i) != null; ++i) {
            this.buttonList.get(i).draw(g2d);
        }
    }
}
