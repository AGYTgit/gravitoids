package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.module.Module;

public abstract class Weapon extends Module {
    private boolean shooting = false;

    public boolean isShooting() {
        return this.shooting;
    }

    public void setShooting(boolean state) {
        this.shooting = state;
    }
}
