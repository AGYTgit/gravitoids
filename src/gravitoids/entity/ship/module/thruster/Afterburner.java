package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ShipController;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.AllowsPowerUp;
import gravitoids.entity.ship.module.UsesEnergy;
import gravitoids.entity.ship.powerUp.Dash;
import gravitoids.math.Vec2;

public final class Afterburner extends Thruster implements UsesEnergy, AllowsPowerUp {
    private static final double THRUST_STRENGTH = 0.8;
    private static final double ENERGY_DRAW = 3;
    private static final String NAME = "Afterburner";

    private Ship ship;

    public Afterburner(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;

        this.getShipController().addPowerUp(new Dash(this.ship, shipController));
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAW;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isUp());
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
