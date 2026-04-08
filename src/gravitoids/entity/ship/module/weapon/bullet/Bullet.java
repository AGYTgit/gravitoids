package gravitoids.entity.ship.module.weapon.bullet;

import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.physics.PCore;

public abstract class Bullet extends Entity implements Damageable {
    protected Bullet(PCore pCore) {
        super(pCore);
    }

    public abstract void update();
}
