package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Thruster extends Module {
    protected Thruster(String name, ShipController shipController) {
        super(name, shipController);
    }
}
