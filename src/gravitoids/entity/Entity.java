package gravitoids.entity;

import java.util.ArrayList;

import gravitoids.entity.physics.PCore;

public abstract class Entity {
    public final PCore pCore;

    public Entity(PCore pCore) {
        this.pCore = pCore;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public abstract void update(ArrayList<Entity> entities);
}
