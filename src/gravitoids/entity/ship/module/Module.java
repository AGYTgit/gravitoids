package gravitoids.entity.ship.module;

import gravitoids.entity.ship.ShipController;

public abstract class Module {
    private String name;
    private final ShipController moduleController;
    private boolean active = false;

    protected Module(String name, ShipController shipController) {
        this.name = name;
        this.moduleController = shipController;
    }

    public String getName() {
        return this.name;
    }

    public void update() {
        this.passiveAction();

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
    protected abstract void passiveAction();
}
