package gravitoids.entity.ship.powerUp;

import gravitoids.entity.ship.ShipController;

/**
 * Base for all powerUps
 */
public abstract class PowerUp {
    private String name;
    private final ShipController sc;
    private boolean active = false;

    /**
     * Creates a new PowerUp with a given name and shipController
     */
    protected PowerUp(String name, ShipController shipController) {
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
     * If is active calls the action method
     */
    public void update() {
        if (this.active) {
            this.action();
        }
    }

    /**
     * Gets shipController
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
     * Gets active flag
     */
    protected boolean isActive() {
        return this.active;
    }

    /**
     * Action to happen when using powerUp
     */
    protected abstract void action();
}
