package com.gravitoids;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyAdapter extends KeyAdapter {
    private Ship ship;

    GameKeyAdapter(Ship ship) {
        this.ship = ship;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_ESCAPE: {
                System.exit(0);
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
