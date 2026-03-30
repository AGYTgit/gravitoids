package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;

public class InertialDampener extends Stabilizer implements UsesEnergy {
    private static final double BRAKE_STRENGTH = 0.05;
    private static final double DRAG_MAGNITUDE = 0.01;
	private static final double ENERGY_DRAW = 1;

    private Ship ship;

    public InertialDampener(Ship ship) {
        this.ship = ship;
    }

	@Override
	public double getEnergyDrain() {
        return ENERGY_DRAW;
	}

    @Override
    public void stabilize() {
        ship.getPCore().applyDrag(1 - DRAG_MAGNITUDE);
    }

    @Override
    public void brake() {
        ship.getPCore().applyDrag(1 - BRAKE_STRENGTH);
    }

    @Override
    public void update() {
        this.stabilize();

        if (!this.isActive()) {
            return;
        }

        this.brake();
    }
}
