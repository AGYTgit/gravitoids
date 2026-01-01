package com.gravitoids;

import javax.swing.JPanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class GameMouseAdapter extends MouseAdapter {
    private JPanel panel;
    private Menu startMenu;
    private Menu pauseMenu;
    private Menu gameOverMenu;

    public GameMouseAdapter(JPanel panel, Menu startMenu, Menu pauseMenu, Menu gameOverMenu) {
        this.panel = panel;
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
        this.gameOverMenu = gameOverMenu;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        this.panel.requestFocusInWindow();

        if (event.getButton() == MouseEvent.BUTTON1) {
            this.startMenu.setPressedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.pauseMenu.setPressedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.gameOverMenu.setPressedButtonIndex(new Vector2D(event.getX(), event.getY()));
        }
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        this.panel.requestFocusInWindow();

        if (event.getButton() == MouseEvent.BUTTON1) {
            this.startMenu.setReleasedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.pauseMenu.setReleasedButtonIndex(new Vector2D(event.getX(), event.getY()));
            this.gameOverMenu.setReleasedButtonIndex(new Vector2D(event.getX(), event.getY()));
        }
    }
}
