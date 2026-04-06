package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;
import gravitoids.math.Vec2;

public final class Afterburner extends Thruster implements UsesEnergy {
    private static final double THRUST_STRENGTH = 0.8;
    private static final double ENERGY_DRAW = 3;
    private static final String name = "Afterburner";

    private Ship ship;

    public Afterburner(Ship ship, ShipController shipController) {
        super(name, shipController);
        this.ship = ship;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAW;
    }

    @Override
    public void update() {
        this.setActive(this.getModuleController().isUp());
        super.update();
    }

    @Override
    protected void action() {
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation()));
        this.ship.getPCore().applyEnergyInDirection(direction, THRUST_STRENGTH);
    }

    @Override protected void passiveAction() {}
}
