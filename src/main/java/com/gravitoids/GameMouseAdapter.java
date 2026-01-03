package com.gravitoids;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Extends the awt MouseAdapter and overrides it's methods mousePressed and mouseReleased to interact with the Menu objects.
 */
public class GameMouseAdapter extends MouseAdapter {
    private Menu startMenu;
    private Menu pauseMenu;
    private Menu gameOverMenu;

    /**
     * Creates a new GameKeyAdapter.
     * @param startMenu    [Menu] Used for controlling the startMenu.
     * @param pauseMenu    [Menu] Used for controlling the pauseMenu.
     * @param gameOverMenu [Menu] Used for controlling the gameOverMenu.
     */
    public GameMouseAdapter(Menu startMenu, Menu pauseMenu, Menu gameOverMenu) {
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
        this.gameOverMenu = gameOverMenu;
    }

    /**
     * Overrides the mousePressed method to interact with the menus.
     * @param e [MouseEvent] Event for determining which mouse button was pressed.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() != MouseEvent.BUTTON1) {
            return;
        }

        this.startMenu.checkForButtonPress(new Vector2D(e.getX(), e.getY()));
        this.pauseMenu.checkForButtonPress(new Vector2D(e.getX(), e.getY()));
        this.gameOverMenu.checkForButtonPress(new Vector2D(e.getX(), e.getY()));
    }

    /**
     * Overrides the mouseReleased method to interact with the menus.
     * @param e [MouseEvent] Event for determining which mouse button was released.
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getButton() != MouseEvent.BUTTON1) {
            return;
        }

        this.startMenu.checkForButtonRelease(new Vector2D(e.getX(), e.getY()));
        this.pauseMenu.checkForButtonRelease(new Vector2D(e.getX(), e.getY()));
        this.gameOverMenu.checkForButtonRelease(new Vector2D(e.getX(), e.getY()));
    }
}
