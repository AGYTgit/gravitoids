package com.gravitoids;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Extends the awt KeyAdapter and overrides it's methods keyPressed and keyReleased to interact with the Menu and Ship objects.
 */
public class GameKeyAdapter extends KeyAdapter {
    private Game game;
    private Menu startMenu;
    private Menu pauseMenu;
    private Menu gameOverMenu;

    /**
     * Creates a new GameKeyAdapter.
     * @param game         [Game] Used for controlling the ship/player movement.
     * @param startMenu    [Menu] Used for controlling the startMenu.
     * @param pauseMenu    [Menu] Used for controlling the pauseMenu.
     * @param gameOverMenu [Menu] Used for controlling the gameOverMenu.
     */
    GameKeyAdapter(Game game, Menu startMenu, Menu pauseMenu, Menu gameOverMenu) {
        this.game = game;
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
        this.gameOverMenu = gameOverMenu;
    }

    /**
     * Overrides the keyPressed method to interact with the menus and ship/player.
     * @param e [KeyEvent] Event for determining which key was pressed.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_ESCAPE: {
                if (this.startMenu.getVisibility()) {
                    System.out.printf("exit\n");
                    this.startMenu.pressButtonAt(1);
                    break;
                }

                if (this.pauseMenu.getVisibility()) {
                    this.pauseMenu.pressButtonAt(0);
                    break;
                }

                if (this.gameOverMenu.getVisibility()) {
                    this.gameOverMenu.pressButtonAt(0);
                    break;
                }
                break;
            } case KeyEvent.VK_SPACE: {
                this.game.getShip().setShooting(true);
                break;
            } case KeyEvent.VK_Y: case KeyEvent.VK_W: {
                this.game.getShip().setThrusting(true);
                break;
            } case KeyEvent.VK_E: case KeyEvent.VK_S: {
                this.game.getShip().setBraking(true);
                break;
            } case KeyEvent.VK_A: case KeyEvent.VK_O: {
                this.game.getShip().setRotatingCCW(true);
                break;
            } case KeyEvent.VK_U: case KeyEvent.VK_D: {
                this.game.getShip().setRotatingCW(true);
                break;
            }
        }
    }

    /**
     * Overrides the keyReleased method to interact with the menus and ship/player.
     * @param e [KeyEvent] Event for determining which key was released.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_ESCAPE: {
                if (this.startMenu.getVisibility()) {
                    System.out.printf("exit\n");
                    this.startMenu.releaseButtonAt(1);
                    break;
                }

                if (this.gameOverMenu.getVisibility()) {
                    System.out.printf("back\n");
                    this.gameOverMenu.releaseButtonAt(0);
                    break;
                }

                if (this.pauseMenu.getVisibility()) {
                    System.out.printf("resume\n");
                    this.pauseMenu.releaseButtonAt(0);
                } else {
                    System.out.printf("pasue\n");
                    this.pauseMenu.setVisibility(true);
                }
                break;
            } case KeyEvent.VK_SPACE: {
                this.game.getShip().setShooting(false);
                break;
            } case KeyEvent.VK_Y: case KeyEvent.VK_W: {
                this.game.getShip().setThrusting(false);
                break;
            } case KeyEvent.VK_E: case KeyEvent.VK_S: {
                this.game.getShip().setBraking(false);
                break;
            } case KeyEvent.VK_O: case KeyEvent.VK_A: {
                this.game.getShip().setRotatingCCW(false);
                break;
            } case KeyEvent.VK_U: case KeyEvent.VK_D: {
                this.game.getShip().setRotatingCW(false);
                break;
            }
        }
    }
}
