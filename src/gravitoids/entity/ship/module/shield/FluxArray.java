package gravitoids.entity.ship.module.shield;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.IUsesEnergy;

/**
 * Light shield with fast recharge rate but low capacity and moderate moderate energy cost
 */
public final class FluxArray extends Shield implements IUsesEnergy {
    private static final int MAX_HEALTH_CAPACITY = 3;
    private static final int MAX_SHIELD_CAPACITY = 2;
    private static final double RECHARGE_RATE = 0.00666;
    private static final double ENERGY_DRAIN = 0.01;
    private static final String NAME = "Flux Array";

    private double healthCapacity = MAX_HEALTH_CAPACITY;
    private double shieldCapacity = MAX_SHIELD_CAPACITY;

    private boolean shielded = true;

    /**
     * Creates a new Shield with a given shipController
     */
    public FluxArray(ShipController shipController) {
        super(NAME, shipController, MAX_HEALTH_CAPACITY, MAX_SHIELD_CAPACITY);
    }

    @Override
    public double getHealthCapacity() {
        return this.healthCapacity;
    }

    @Override
    public double getShieldCapacity() {
        if (!this.shielded) {
            return 0;
        }
        return this.shieldCapacity;
    }
    
    @Override
    public void takeDamage(double value) {
        if (this.shielded) {
            this.shieldCapacity -= value;
            if (this.shieldCapacity <= 0) {
                this.shieldCapacity = 0;
                this.shielded = false;
            }
            return;
        }

        this.healthCapacity -= value;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAIN;
    }

    @Override
    protected void action() {
    }

    @Override
    protected void passiveAction() {
        if (this.shieldCapacity < MAX_SHIELD_CAPACITY) {
            this.getShipController().getBattery().drainCapacity(ENERGY_DRAIN);
            this.shieldCapacity += RECHARGE_RATE;
            if (this.shieldCapacity > MAX_SHIELD_CAPACITY) {
                this.shieldCapacity = MAX_SHIELD_CAPACITY;
            }
        }

        if (this.shieldCapacity >= 1) {
            this.shielded = true;
        }
    }
}
