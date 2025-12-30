package com.gravitoids;

import javax.swing.JPanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class GameMouseAdapter extends MouseAdapter {
    private JPanel panel;
    private Menu startMenu;
    private Menu pauseMenu;

    public GameMouseAdapter(JPanel panel, Menu startMenu, Menu pauseMenu) {
        this.panel = panel;
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        this.panel.requestFocusInWindow();

        if (event.getButton() == MouseEvent.BUTTON1) {
            this.startMenu.getPressedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.pauseMenu.getPressedButtonIndex(new Vector2D(event.getX(), event.getY()));
        }
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        this.panel.requestFocusInWindow();

        if (event.getButton() == MouseEvent.BUTTON1) {
            this.startMenu.getReleasedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.pauseMenu.getReleasedButtonIndex(new Vector2D(event.getX(), event.getY()));
        }
    }
}
