package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.module.Module;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;

/**
 * For ranged destruction of Asteroids
 */
public abstract class Weapon extends Module {
    /**
     * Creates a new Weapon with a given name and shipController
     */
    protected Weapon(String name, ShipController shipController) {
        super(name, shipController);
    }

    /**
     * Uses the weapon
     */
    protected abstract void shoot();
    /**
     * Creates the projectile to be shot with a given angle (radians) offset from the ship's direction
     */
    protected abstract Projectile createProjectile(double offsetRad);
}
