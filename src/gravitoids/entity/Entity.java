package gravitoids.entity;

import gravitoids.core.ScreenSize;
import gravitoids.entity.physics.PCore;
import gravitoids.math.Vec2;

/**
 * Abstract class extended by Ship and various Asteroids and Projectiles
 */
public abstract class Entity {
    private static final double OUT_OF_BOUNDS_MULTIPLIER = 0.75;
    private final PCore pCore;
    private boolean collidable = true;
    private boolean outOfBounds = false;

    /**
     * Creates new Entity with givet pCore
     */
    public Entity(PCore pCore) {
        this.pCore = pCore;
    }

    /**
     * Gets the pCore
     */
    public PCore getPCore() {
        return this.pCore;
    }

    /**
     * Gets whether self is collidable
     */
    public boolean isCollidable() {
        return this.collidable;
    }

    /**
     * Sets self's collidability
     */
    public void setCollidable(boolean state) {
        this.collidable = state;
    }

    /**
     * Gets whether self is out of bounds (out of visible screen + offset)
     */
    public boolean isOutOfBounds() {
        return this.outOfBounds;
    }

    /**
     * Updates self's out of bounds flag
     */
    public void update() {
        Vec2 outOfBoundsDistance = ScreenSize.getSize().mul(OUT_OF_BOUNDS_MULTIPLIER);
        double outOfBoundsDistanceNorm = outOfBoundsDistance.norm();

        Vec2 center = ScreenSize.getSize().div(2);
        Vec2 position = this.getPCore().getPosition();
        Vec2 distance = center.sub(position);
        double distanceNorm = distance.norm();

        if (distanceNorm > outOfBoundsDistanceNorm) {
            this.outOfBounds = true;
        }
    }
}
