package gravitoids.entity.ship.module.weapon.projectile;

import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.physics.PCore;

public abstract class Projectile extends Entity implements Renderable, Damageable {
    protected Projectile(PCore pCore) {
        super(pCore);
    }

    public abstract double getDamageMultiplyer();
}
