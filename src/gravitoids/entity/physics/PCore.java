package gravitoids.entity.physics;

import gravitoids.math.Vec2;

public class PCore {
    private Vec2 position;

    public PCore(Vec2 position) {
        this.position = position;
    }

    public Vec2 getPosition() {
        return this.position;
    }
}
