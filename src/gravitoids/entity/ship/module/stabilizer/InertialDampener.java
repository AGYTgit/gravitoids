package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.IUsesEnergy;

/**
 * Moderately weak stabilizer with low energy cost and moderate gravity resistance
 */
public class InertialDampener extends Stabilizer implements IUsesEnergy {
    private static final double BRAKE_STRENGTH = 0.05;
    private static final double DRAG_MAGNITUDE = 0.01;
    private static final double GRAVITY_MULTIPLIER = 0.1;
    private static final double ENERGY_DRAIN = 1;
    private static final String NAME = "Inertial Dampener";

    private Ship ship;

    /**
     * Creates a new Stabilizer with a given ship and shipController
     */
    public InertialDampener(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAIN;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isDown());
        super.update();
    }

    @Override
    protected void action() {
        this.ship.getPCore().applyDrag(1 - BRAKE_STRENGTH);
    }

    @Override
    protected void passiveAction() {
        this.ship.getPCore().applyDrag(1 - DRAG_MAGNITUDE);
        this.ship.getPCore().setGravityMultiplier(GRAVITY_MULTIPLIER);
    }
}
