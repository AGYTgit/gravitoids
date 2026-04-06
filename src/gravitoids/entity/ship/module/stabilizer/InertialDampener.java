package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;

public class InertialDampener extends Stabilizer implements UsesEnergy {
    private static final double BRAKE_STRENGTH = 0.05;
    private static final double DRAG_MAGNITUDE = 0.01;
    private static final double INVERSE_GRAVITY_RESISTANCE = 0.1;
	private static final double ENERGY_DRAW = 1;
    private static final String name = "Inertial Dampener";

    private Ship ship;

    public InertialDampener(Ship ship, ShipController moduleController) {
        super(name, moduleController);
        this.ship = ship;
    }

	@Override
	public double getEnergyDrain() {
        return ENERGY_DRAW;
	}

    @Override
    public void update() {
        this.setActive(this.getModuleController().isDown());
        super.update();
    }

    @Override
    protected void action() {
        this.ship.getPCore().applyDrag(1 - BRAKE_STRENGTH);
    }

    @Override
    protected void passiveAction() {
        this.ship.getPCore().applyDrag(1 - DRAG_MAGNITUDE);
        this.ship.getPCore().setInverseGravityResistange(INVERSE_GRAVITY_RESISTANCE);
    }
}
