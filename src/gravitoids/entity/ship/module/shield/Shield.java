package gravitoids.entity.ship.module.shield;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

/**
 * Ship's health and rechargeable shield
 */
public abstract class Shield extends Module {
    private final int maxHealth;
    private final int maxShield;

    /**
     * Creates a new Shield with a given name and shipController
     */
    protected Shield(String name, ShipController shipController, int maxHealth, int maxShield) {
        super(name, shipController);
        this.maxHealth = maxHealth;
        this.maxShield = maxShield;
    }

    /**
     * Gets max health capacity
     */
    public int getMaxHealthCapacity() {
        return this.maxHealth;
    }

    /**
     * Gets max shield capacity
     */
    public int getMaxShieldhCapacity() {
        return this.maxShield;
    }

    /**
     * Gets current health capacity
     */
    public abstract double getHealthCapacity();
    /**
     * Gets current shield capacity
     */
    public abstract double getShieldCapacity();
    /**
     * Applies damage
     */
    public abstract void takeDamage(double value);
}
