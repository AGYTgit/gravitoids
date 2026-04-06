package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Stabilizer extends Module {
    protected Stabilizer(String name, ShipController moduleController) {
        super(name, moduleController);
    }
}
