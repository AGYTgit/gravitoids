package gravitoids.entity;

import java.util.ArrayList;

import gravitoids.entity.physics.PCore;

public abstract class Entity {
    private final PCore pCore;
    private boolean collidable;

    public Entity(PCore pCore) {
        this.pCore = pCore;
    }

    public PCore getPCore() {
        return this.pCore;
    }

    public boolean isCollidable() {
        return this.collidable;
    }

    public void setCollidable(boolean state) {
        this.collidable = state;
    }

    public abstract void update(ArrayList<Entity> entities);
}
