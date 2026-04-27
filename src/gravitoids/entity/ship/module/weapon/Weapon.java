package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;

public abstract class Weapon extends Module {
    protected Weapon(String name, ShipController shipController) {
        super(name, shipController);
    }

    protected abstract void shoot();

    protected abstract Projectile createProjectile(double offsetRad);
}
