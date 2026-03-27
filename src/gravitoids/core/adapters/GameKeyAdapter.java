package gravitoids.core.adapters;

import gravitoids.entity.Controllable;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

public class GameKeyAdapter extends KeyAdapter {
    private Controllable entity;

    public GameKeyAdapter(Controllable entity) {
        this.entity = entity;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        setControllables(true, e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        setControllables(false, e);
    }

    private void setControllables(boolean pressed, KeyEvent e) {
        int key = e.getKeyCode();
        Consumer<Controllable> action = switch (key) {
            case KeyEvent.VK_SPACE -> c -> c.setShooting(pressed);
            case KeyEvent.VK_Y, KeyEvent.VK_W -> c -> c.setThrusting(pressed);
            case KeyEvent.VK_E, KeyEvent.VK_S -> c -> c.setBraking(pressed);
            case KeyEvent.VK_O, KeyEvent.VK_A -> c -> c.setRotatingCCW(pressed);
            case KeyEvent.VK_U, KeyEvent.VK_D -> c -> c.setRotatingCW(pressed);
            default -> null;
        };
        if (action == null) {
            return;
        }

        action.accept(this.entity);
    }
}
