package gravitoids.entity.ship.powerUp;

import gravitoids.entity.ship.ShipController;

public abstract class PowerUp {
    private String name;
    private final ShipController moduleController;
    private boolean active = false;

    protected PowerUp(String name, ShipController shipController) {
        this.name = name;
        this.moduleController = shipController;
    }

    public String getName() {
        return this.name;
    }

    public void update() {
        if (this.active) {
            this.action();
        }
    }

    protected ShipController getShipController() {
        return this.moduleController;
    }

    protected void setActive(boolean state) {
        this.active = state;
    }

    protected abstract void action();
}
