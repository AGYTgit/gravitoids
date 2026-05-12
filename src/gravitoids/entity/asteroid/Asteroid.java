package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.entity.Renderable;
import gravitoids.entity.Entity;

/**
 * Base for every Asteroid
 */
public abstract class Asteroid extends Entity implements Renderable {
    /**
     * Creates a new Asteroid with a given pCore
     */
    public Asteroid(PCore pCore) {
        super(pCore);
    }
}
