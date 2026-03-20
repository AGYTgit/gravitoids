package gravitoids.adapters;

import gravitoids.entity.ship.Ship;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyAdapter extends KeyAdapter {
    private Ship ship;

    public GameKeyAdapter(Ship ship) {
        this.ship = ship;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_SPACE: {
                this.ship.shoot(true);
                break;
            } case KeyEvent.VK_Y: case KeyEvent.VK_W: {
                this.ship.thrust(true);
                break;
            } case KeyEvent.VK_E: case KeyEvent.VK_S: {
                this.ship.brake(true);
                break;
            } case KeyEvent.VK_O: case KeyEvent.VK_A: {
                this.ship.rotateCCW(true);
                break;
            } case KeyEvent.VK_U: case KeyEvent.VK_D: {
                this.ship.rotateCW(true);
                break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_SPACE: {
                this.ship.shoot(false);
                break;
            } case KeyEvent.VK_Y: case KeyEvent.VK_W: {
                this.ship.thrust(false);
                break;
            } case KeyEvent.VK_E: case KeyEvent.VK_S: {
                this.ship.brake(false);
                break;
            } case KeyEvent.VK_O: case KeyEvent.VK_A: {
                this.ship.rotateCCW(false);
                break;
            } case KeyEvent.VK_U: case KeyEvent.VK_D: {
                this.ship.rotateCW(false);
                break;
            }
        }
    }
}
