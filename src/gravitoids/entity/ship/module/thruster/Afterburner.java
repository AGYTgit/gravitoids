package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;
import gravitoids.math.Vec2;

public final class Afterburner extends Thruster implements UsesEnergy {
    private static final double THRUST_STRENGTH = 0.8;
    private static final double ENERGY_DRAW = 3;

	private Ship ship;

    public Afterburner(Ship ship) {
        this.ship = ship;
    }

	@Override
	public double getEnergyDrain() {
        return ENERGY_DRAW;
	}

	@Override
	public void action() {
        if (!this.isActive()) {
            return;
        }

        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation()));
        this.ship.getPCore().applyEnergyInDirection(direction, THRUST_STRENGTH);
	}
}
