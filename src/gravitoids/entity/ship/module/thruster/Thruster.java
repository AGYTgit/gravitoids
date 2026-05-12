package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

/**
 * Pushes the ship forward
 */
public abstract class Thruster extends Module {
    /**
     * Creates a new Thruster with a given name and shipController
     */
    protected Thruster(String name, ShipController shipController) {
        super(name, shipController);
    }
}
