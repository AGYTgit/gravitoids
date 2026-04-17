package gravitoids.entity.ship.module.shield;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Shield extends Module {
    private final int maxHealth;
    private final int maxShield;

    protected Shield(String name, ShipController shipController, int maxHealth, int maxShield) {
        super(name, shipController);
        this.maxHealth = maxHealth;
        this.maxShield = maxShield;
    }

    public int getMaxHealthCapacity() {
        return this.maxHealth;
    }

    public int getMaxShieldhCapacity() {
        return this.maxShield;
    }

    public abstract double getHealthCapacity();
    public abstract double getShieldCapacity();
    public abstract void takeDamage(double value);
}
