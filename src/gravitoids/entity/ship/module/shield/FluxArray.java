package gravitoids.entity.ship.module.shield;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;

public final class FluxArray extends Shield implements UsesEnergy {
    private static final double MAX_HEALTH_CAPACITY = 5;
    private static final double MAX_SHIELD_CAPACITY = 3;
    private static final double RECHARGE_RATE = 0.02;
    private static final double ENERGY_DRAW = 3;
    private static final String NAME = "Flux Array";

    private double healthCapacity = MAX_HEALTH_CAPACITY;
    private double shieldCapacity = MAX_SHIELD_CAPACITY;

    private Ship ship;

	public FluxArray(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    @Override
    public double getHealthCapacity() {
        return this.healthCapacity;
    }

    @Override
    public double getMaxHealthCapacity() {
        return MAX_HEALTH_CAPACITY;
    }

    @Override
    public double getShieldCapacity() {
        return this.shieldCapacity;
    }

    @Override
    public double getMaxShieldhCapacity() {
        return MAX_SHIELD_CAPACITY;
    }

    @Override
    public void takeDamage(double value) {
        if (this.shieldCapacity > 0) {
            this.shieldCapacity -= value;
            if (this.shieldCapacity < 0) {
                this.shieldCapacity = 0;
            }
            return;
        }

        this.healthCapacity -= value;
    }

	@Override
	public double getEnergyDrain() {
        return ENERGY_DRAW;
	}

	@Override
	protected void action() {} // NOTE: maybe add toggle option for shield?

	@Override
	protected void passiveAction() {
        // if (this.shieldCapacity < MAX_SHIELD_CAPACITY) {
        //     this.shieldCapacity += RECHARGE_RATE;
        //     if (this.shieldCapacity > MAX_SHIELD_CAPACITY) {
        //         this.shieldCapacity = MAX_SHIELD_CAPACITY;
        //     }
        // }
	}
}
