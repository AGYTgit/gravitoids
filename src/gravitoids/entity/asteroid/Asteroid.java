package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.entity.Renderable;
import gravitoids.entity.Entity;

public abstract class Asteroid extends Entity implements Renderable {
    public Asteroid(PCore pCore) {
        super(pCore);
    }
}
