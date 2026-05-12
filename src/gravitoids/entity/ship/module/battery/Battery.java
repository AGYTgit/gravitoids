package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

/**
 * Battery module for ship's energy
 */
public abstract class Battery extends Module {
    /**
     * Creates a new Battery with a given name and shipController
     */
    protected Battery(String name, ShipController shipController) {
        super(name, shipController);
    }

    /**
     * Gets max capacity
     */
    public abstract int getMaxCapacity();
    /**
     * Gets current capacity
     */
    public abstract double getCapacity();
    /**
     * Drains capacity
     */
    public abstract void drainCapacity(double c);
    /**
     * Gets rechargeRate
     */
    public abstract double getRechargeRate();
    /**
     * Recharges capacity
     */
    public abstract void recharge(double value);
}
