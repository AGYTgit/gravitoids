package gravitoids.entity.ship.powerUp;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.weapon.KineticAccelerator;
import gravitoids.entity.ship.module.weapon.Weapon;
import gravitoids.entity.ship.IUsesEnergy;
import gravitoids.entity.ship.ICostsEnergy;
import gravitoids.math.Vec2;

public final class RapidFire extends PowerUp implements ICostsEnergy, IUsesEnergy {
    private static final String NAME = "RapidFire";
    private static final double ENERGY_COST = 1;
    private static final double ENERGY_DRAIN = 0.05;

    private boolean isShooting = false;

    private Ship ship;

    public RapidFire(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isSpecial());
        if (!this.isActive() && this.isShooting) {
            this.isShooting = false;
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
        if (!this.isShooting) {
            if (this.getShipController().getBattery().getCapacity() < ENERGY_COST) {
                return;
            }
            this.isShooting = true;
            this.getShipController().getBattery().drainCapacity(ENERGY_COST);
        }

        this.safeAction();

        if (this.getShipController().getBattery().getCapacity() < ENERGY_DRAIN) {
            this.isShooting = false;
            return;
        }
        this.getShipController().getBattery().drainCapacity(ENERGY_DRAIN);
    }

    private void safeAction() {
        Weapon weapon = this.getShipController().getWeapon();
        if (weapon instanceof KineticAccelerator kineticAccelerator) {
            kineticAccelerator.shootOverride();
        }
    }
}
