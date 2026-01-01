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
