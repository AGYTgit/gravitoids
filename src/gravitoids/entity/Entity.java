package gravitoids.entity;

import gravitoids.core.ScreenSize;
import gravitoids.entity.physics.PCore;
import gravitoids.math.Vec2;

public abstract class Entity {
    private static final double OUT_OF_BOUNDS_MULTIPLIER = 0.75;
    private final PCore pCore;
    private boolean collidable;
    private boolean outOfBounds = false;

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

    public boolean isOutOfBounds() {
        return this.outOfBounds;
    }

    public void update() {
        Vec2 outOfBoundsDistance = ScreenSize.getSize().mul(OUT_OF_BOUNDS_MULTIPLIER);
        double outOfBoundsDistanceNorm = outOfBoundsDistance.norm();

        Vec2 center = ScreenSize.getSize().div(2);
        Vec2 position = this.getPCore().getPosition();
        Vec2 distance = center.sub(position);
        double distanceNorm = distance.norm();

        if (distanceNorm > outOfBoundsDistanceNorm) {
            this.outOfBounds = true;

            if (this instanceof Damageable damageable) {
                damageable.takeDamage(9999);
            }
        }
    }
}
