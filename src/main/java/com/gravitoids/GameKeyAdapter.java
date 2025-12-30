package com.gravitoids;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyAdapter extends KeyAdapter {
    private Ship ship;
    private Menu startMenu;
    private Menu pauseMenu;

    GameKeyAdapter(Ship ship, Menu startMenu, Menu pauseMenu) {
        this.startMenu = startMenu;
        this.pauseMenu = pauseMenu;
        this.ship = ship;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_ESCAPE: {
                System.out.printf("%b %b\n", this.startMenu.getVisibility(), this.pauseMenu.getVisibility());
                if (!this.startMenu.getVisibility()) {
                    this.pauseMenu.setVisibility(!this.pauseMenu.getVisibility());
                }
                break;
            } case KeyEvent.VK_SPACE: {
                this.ship.setShooting(true);
                break;
            } case KeyEvent.VK_Y: {
                this.ship.setThrusting(true);
                break;
            } case KeyEvent.VK_E: {
                this.ship.setBraking(true);
                break;
            } case KeyEvent.VK_O: {
                this.ship.setRotatingCCW(true);
                break;
            } case KeyEvent.VK_U: {
                this.ship.setRotatingCW(true);
                break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_SPACE: {
                this.ship.setShooting(false);
                break;
            } case KeyEvent.VK_Y: {
                this.ship.setThrusting(false);
                break;
            } case KeyEvent.VK_E: {
                this.ship.setBraking(false);
                break;
            } case KeyEvent.VK_O: {
                this.ship.setRotatingCCW(false);
                break;
            } case KeyEvent.VK_U: {
                this.ship.setRotatingCW(false);
                break;
            }
        }
    }
}
