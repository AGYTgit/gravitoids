package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

/**
 * Used for braking and gravitational resistance
 */
public abstract class Stabilizer extends Module {
    /**
     * Creates a new Stabilizer with a given name and shipController
     */
    protected Stabilizer(String name, ShipController moduleController) {
        super(name, moduleController);
    }
}
