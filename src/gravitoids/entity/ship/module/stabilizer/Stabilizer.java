package gravitoids.entity.ship.module.stabilizer;

import gravitoids.entity.ship.module.Module;

public abstract class Stabilizer extends Module {
    public abstract void stabilize();
    public abstract void brake();
}
