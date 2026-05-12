package gravitoids.entity.ship.module;

import gravitoids.entity.ship.ShipController;

/**
 * Base for all ship modules
 */
public abstract class Module {
    private String name;
    private final ShipController sc;
    private boolean active = false;

    /**
     * Creates a new Madule with a given name and shipController
     */
    protected Module(String name, ShipController shipController) {
        this.name = name;
        this.sc = shipController;
    }

    /**
     * Gets name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Calls passiveAction and action if is active
     */
    public void update() {
        this.passiveAction();

        if (this.active) {
            this.action();
        }
    }

    /**
     * Gets shipCortroller
     */
    protected ShipController getShipController() {
        return this.sc;
    }

    /**
     * Sets active flag
     */
    protected void setActive(boolean state) {
        this.active = state;
    }

    /**
     * Base for action
     */
    protected abstract void action();
    /**
     * Base for passiveAction
     */
    protected abstract void passiveAction();
}
