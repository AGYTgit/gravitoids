package com.gravitoids;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyAdapter extends KeyAdapter {
    private Game game;
    private Menu startMenu;
    private Menu pauseMenu;
    private Menu gameOverMenu;

    GameKeyAdapter(Game game, Menu startMenu, Menu pauseMenu, Menu gameOverMenu) {
        this.game = game;
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
        this.gameOverMenu = gameOverMenu;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_ESCAPE: {
                if (this.gameOverMenu.getVisibility()) {
                    System.out.printf("back\n");
                    this.gameOverMenu.pressedButtonIndexOverride(0);
                    break;
                }

                if (!this.startMenu.getVisibility()) {
                    System.out.printf("%s\n", this.pauseMenu.getVisibility() ? "resume" : "pause");
                    this.pauseMenu.setVisibility(!this.pauseMenu.getVisibility());
                }
                break;
            } case KeyEvent.VK_SPACE: {
                this.game.getShip().setShooting(true);
                break;
            } case KeyEvent.VK_Y: {
                this.game.getShip().setThrusting(true);
                break;
            } case KeyEvent.VK_E: {
                this.game.getShip().setBraking(true);
                break;
            } case KeyEvent.VK_O: {
                this.game.getShip().setRotatingCCW(true);
                break;
            } case KeyEvent.VK_U: {
                this.game.getShip().setRotatingCW(true);
                break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_SPACE: {
                this.game.getShip().setShooting(false);
                break;
            } case KeyEvent.VK_Y: {
                this.game.getShip().setThrusting(false);
                break;
            } case KeyEvent.VK_E: {
                this.game.getShip().setBraking(false);
                break;
            } case KeyEvent.VK_O: {
                this.game.getShip().setRotatingCCW(false);
                break;
            } case KeyEvent.VK_U: {
                this.game.getShip().setRotatingCW(false);
                break;
            }
        }
    }
}
