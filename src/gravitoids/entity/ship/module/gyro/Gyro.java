package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

/**
 * Rotates the ship
 */
public abstract class Gyro extends Module {
    /**
     * Creates a new Gyro with a given name and shipController
     */
    protected Gyro(String name, ShipController shipController) {
        super(name, shipController);
    }
}
