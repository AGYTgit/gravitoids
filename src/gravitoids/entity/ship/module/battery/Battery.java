package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Battery extends Module {
    protected Battery(String name, ShipController shipController) {
        super(name, shipController);
    }

    public abstract int getMaxCapacity();
    public abstract double getCapacity();
    public abstract void drainCapacity(double c);
    public abstract double getRechargeRate();
    public abstract void recharge(double value);
}
