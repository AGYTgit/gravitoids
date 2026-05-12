package gravitoids.core.adapters;

import gravitoids.entity.Controllable;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

/**
 * Extends the awt KeyAdapter and propagates key presses directly to a Controllable entity
 */
public class ShipKeyAdapter extends KeyAdapter {
    private Controllable entity;

    /**
     * Creates a new ShipKeyAdapter
     * @param entity [Controllable] the entity to be controlled by the inputs
     */
    public ShipKeyAdapter(Controllable entity) {
        this.entity = entity;
    }

    /**
     * Sets the inner entity to a new one 
     * @param [Controllable] new entity
     */
    public void setController(Controllable newController) {
        this.entity = newController;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        this.setControllables(true, e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        this.setControllables(false, e);
    }

    private void setControllables(boolean pressed, KeyEvent e) {
        if (this.entity == null) {
            return;
        }
        int key = e.getKeyCode();
        Consumer<Controllable> action = switch (key) {
            case KeyEvent.VK_SPACE            -> c -> c.setSpace(pressed);
            case KeyEvent.VK_Y, KeyEvent.VK_W -> c -> c.setUp(pressed);
            case KeyEvent.VK_E, KeyEvent.VK_S -> c -> c.setDown(pressed);
            case KeyEvent.VK_O, KeyEvent.VK_A -> c -> c.setRight(pressed);
            case KeyEvent.VK_U, KeyEvent.VK_D -> c -> c.setLeft(pressed);
            case KeyEvent.VK_SHIFT            -> c -> c.setSpecial(pressed);
            default -> null;
        };
        if (action == null) {
            return;
        }

        action.accept(this.entity);
    }
}
