package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ShipController;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.IAllowsPowerUp;
import gravitoids.entity.ship.IUsesEnergy;
import gravitoids.entity.ship.module.battery.Battery;
import gravitoids.entity.ship.powerUp.Boost;
import gravitoids.math.Vec2;

/**
 * Moderate thruster with moderate energy cost, allows Boost powerUp
 */
public final class Afterburner extends Thruster implements IUsesEnergy, IAllowsPowerUp {
    private static final double THRUST_STRENGTH = 0.8;
    private static final double ENERGY_DRAIN = 0.005;
    private static final String NAME = "Afterburner";

    private Ship ship;

    /**
     * Creates a new Thruster with a given ship and shipController
     */
    public Afterburner(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;

        this.getShipController().addPowerUp(new Boost(this.ship, shipController));
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAIN;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isUp());
        super.update();
    }

    @Override
    protected void action() {
        Battery b = this.getShipController().getBattery();
        if (b.getCapacity() < ENERGY_DRAIN) {
            return;
        }
        this.getShipController().getBattery().drainCapacity(ENERGY_DRAIN);

        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation()));
        this.ship.getPCore().applyEnergyInDirection(direction, THRUST_STRENGTH);
    }

    @Override protected void passiveAction() {
    }
}
