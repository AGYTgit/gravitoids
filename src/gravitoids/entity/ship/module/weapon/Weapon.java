package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;

public abstract class Weapon extends Module {
    protected Weapon(String name, ShipController shipController) {
        super(name, shipController);
    }
}
