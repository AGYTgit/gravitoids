package com.gravitoids;

import java.awt.Graphics2D;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Menu {
    private ArrayList<Button> buttonList = new ArrayList<Button>();
    private boolean isVisible = false;
    private int pressedButtonIndex = -1;

    public int getAndResetPressedButtonIndex() {
        int temp = this.pressedButtonIndex;
        this.pressedButtonIndex = -1;
        return temp;
    }

    public void setVisibility(boolean state) {
        this.isVisible = state;
    }

    public boolean getVisibility() {
        return this.isVisible;
    }

    public void addButton(Button button) {
        this.buttonList.add(button);
    }

    public void getPressedButtonIndex(Vector2D mousePos) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size(); ++i) {
            if (this.buttonList.get(i).wasPressed(mousePos)) {
                return;
            }
        }
    }

    public void getReleasedButtonIndex(Vector2D mousePos) {
        if (!this.isVisible) {
            return;
        }

        for (int i = 0; i < this.buttonList.size(); ++i) {
            if (this.buttonList.get(i).wasReleased(mousePos)) {
                this.pressedButtonIndex = i;
                System.out.printf("i: %d\n", this.pressedButtonIndex);
                return;
            }
        }

        this.pressedButtonIndex = -1;
        System.out.printf("i: %d\n", this.pressedButtonIndex);
    }

    public void draw(Graphics2D g2d) {
        if (!this.isVisible) {
            return;
        }

        for (Button button : this.buttonList) {
            button.draw(g2d);
        }
    }
}
