package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;

public class LightFlywheel extends Gyro implements UsesEnergy {
    private static final double GYRO_STRENGTH = 0.8; // NOTE: move these to parent class as private final and set through super constructor
    private static final double ENERGY_DRAW = 1;

    private Ship ship;

    public LightFlywheel(Ship ship) {
        this.ship = ship;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAW;
    }

    @Override
    public void action() {
        if (!this.isRotating()) {
            return;
        }

        double twoPi = Math.PI * 2;
        double gyroStrength = this.calculateGyroStrengthBasedOnVelocity();

        if (this.isDirectionCW()) {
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
}
