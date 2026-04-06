package gravitoids.entity.ship.module.shield;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Shield extends Module {
    protected Shield(String name, ShipController shipController) {
        super(name, shipController);
    }

    public abstract double getHealthCapacity();
    public abstract double getMaxHealthCapacity();
    public abstract double getShieldCapacity();
    public abstract double getMaxShieldhCapacity();
    public abstract void takeDamage(double value);
}
