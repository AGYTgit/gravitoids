package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Battery extends Module {
    private final double maxCapacity;
    private double output;
    private double capacity;
    private double rechargeRate;

    protected Battery(String name, ShipController shipController, double output, double maxCapacity, double rechargeRate) {
        super(name, shipController);
        this.maxCapacity = maxCapacity;
        this.capacity = this.maxCapacity;
        this.output = output;
        this.rechargeRate = rechargeRate;
    }

    public double getOutput() {
        return output;
    }

    public double getMaxCapacity() {
        return capacity;
    }

    public double getRechargeRate() {
        return rechargeRate;
    }

	protected void recharge(double value) {
        if (this.capacity < this.maxCapacity) {
            this.capacity += value;
            if (this.capacity > this.maxCapacity) {
                this.capacity = this.maxCapacity;
            }
        }
	}
}
