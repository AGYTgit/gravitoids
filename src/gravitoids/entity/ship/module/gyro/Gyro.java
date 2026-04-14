package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Gyro extends Module {
    protected Gyro(String name, ShipController shipController) {
        super(name, shipController);
    }
}
