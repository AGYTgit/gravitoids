package gravitoids.entity.ship.powerUp;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.IUsesEnergy;
import gravitoids.entity.ship.ICostsEnergy;
import gravitoids.math.Vec2;

/**
 * Boost powerUp to quickly accelerate
 */
public final class Boost extends PowerUp implements ICostsEnergy, IUsesEnergy {
    private static final String NAME = "Boost";
    private static final double ENERGY_COST = 2;
    private static final double ENERGY_DRAIN = 0.05;
    private static final double BOOST_SPEED = 15;

    private boolean isBoosting = false;

    private Ship ship;

    /**
     * Creates a new Boost with a given ship and shipController
     */
    public Boost(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isSpecial());
        if (!this.isActive() && this.isBoosting) {
            this.isBoosting = false;
        }
        super.update();
    }

    @Override
    public double getEnergyCost() {
        return ENERGY_COST;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAIN;
    }

    @Override
    protected void action() {
        if (!this.isBoosting) {
            if (this.getShipController().getBattery().getCapacity() < ENERGY_COST) {
                return;
            }
            this.isBoosting = true;
            this.getShipController().getBattery().drainCapacity(ENERGY_COST);
        }

        this.safeAction();

        if (this.getShipController().getBattery().getCapacity() < ENERGY_DRAIN) {
            this.isBoosting = false;
            return;
        }
        this.getShipController().getBattery().drainCapacity(ENERGY_DRAIN);
    }

    private void safeAction() {
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation()));
        this.ship.getPCore().setVelocity(direction.mul(BOOST_SPEED));
    }
}
