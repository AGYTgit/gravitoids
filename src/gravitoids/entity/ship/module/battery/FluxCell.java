package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ShipController;

/**
 * Battery with moderate recharge rate and small capacity
 */
public final class FluxCell extends Battery {
    private static final int MAX_CAPACITY = 5;
    private static final double RECHARGE_RATE = 0.01;
    private static final String NAME = "Flux Cell";

    private double capacity = MAX_CAPACITY;

    /**
     * Creates a new FluxCell
     */
    public FluxCell(ShipController shipController) {
        super(NAME, shipController);
    }

    @Override
    public int getMaxCapacity() {
        return MAX_CAPACITY;
    }

    @Override
    public double getCapacity() {
        return this.capacity;
    }

    @Override
    public void drainCapacity(double c) {
        if (c < 0) {
            return;
        }
        this.capacity -= c;
        if (this.capacity < 0) {
            this.capacity = 0;
        }
    }

    @Override
    public double getRechargeRate() {
        return RECHARGE_RATE;
    }

    @Override
    public void recharge(double value) {
        if (this.capacity < MAX_CAPACITY) {
            this.capacity += value;
            if (this.capacity > MAX_CAPACITY) {
                this.capacity = MAX_CAPACITY;
            }
        }
    }

    @Override
    protected void action() {
    }

    @Override
    protected void passiveAction() {
        this.recharge(RECHARGE_RATE);
    }
}
