package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ModuleController;
import gravitoids.entity.ship.module.Module;

public abstract class Battery extends Module {
    private int output;
    private double capacity;
    private double rechargeRate;

    public int getOutput() {
        return output;
    }

    public double getCapacity() {
        return capacity;
    }

    public double getRechargeRate() {
        return rechargeRate;
    }

	protected void setOutput(int output) {
		this.output = output;
	}

	protected void setCapacity(double capacity) {
		this.capacity = capacity;
	}

	protected void setRechargeRate(double rechargeRate) {
		this.rechargeRate = rechargeRate;
	}
}
