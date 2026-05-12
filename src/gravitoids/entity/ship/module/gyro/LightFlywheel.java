package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.IUsesEnergy;

/**
 * Gyro with low energy cost but low strength
 */
public class LightFlywheel extends Gyro implements IUsesEnergy {
    private static final double GYRO_STRENGTH = 0.01;
    private static final double ENERGY_DRAW = 1;
    private static final String NAME = "Light Flywheel";

    private Ship ship;

    /**
     * Creates a new Gyro with a given ship and shipController
     */
    public LightFlywheel(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAW;
    }

    @Override
    public void update() {
        this.setActive(this.getShipController().isLeft() ||
                this.getShipController().isRight());
        super.update();
    }

    @Override
    protected void action() {
        double twoPi = Math.PI * 2;
        double gyroStrength = this.calculateGyroStrengthBasedOnVelocity();

        if (this.getShipController().isLeft()) {
            this.ship.setRotation((this.ship.getRotation() + twoPi * gyroStrength) % twoPi);
        } else {
            this.ship.setRotation((this.ship.getRotation() - twoPi * gyroStrength + twoPi) % twoPi);
        }
    }

    private double calculateGyroStrengthBasedOnVelocity() {
        double angularResistance = this.ship.getPCore().getVelocity().norm() * this.ship.getPCore().getMass() / 10;
        if (angularResistance < 1) {
            return GYRO_STRENGTH;
        }

        return GYRO_STRENGTH / angularResistance;
    }

    @Override
    protected void passiveAction() {
    }
}
