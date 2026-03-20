package gravitoids.entity;

import gravitoids.entity.physics.PCore;

public abstract class Entity {
    public final PCore pCore;

    public Entity(PCore pCore) {
        this.pCore = pCore;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public abstract void update();
}
