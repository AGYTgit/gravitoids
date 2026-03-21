package gravitoids.entity;

import gravitoids.entity.physics.PCore;

public interface Collidable {
    public void handleCollision(PCore pCore); // NOTE: subject to change
}
