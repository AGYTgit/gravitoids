package gravitoids.entity.ship.powerUp;

import gravitoids.entity.ship.ShipController;

public abstract class PowerUp {
    private String name;
    private final ShipController sc;
    private boolean active = false;


    protected PowerUp(String name, ShipController shipController) {
        this.name = name;
        this.sc = shipController;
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
        return this.sc;
    }

    protected void setActive(boolean state) {
        this.active = state;
    }

    protected boolean isActive() {
        return this.active;
    }

    protected abstract void action();
}
