package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.module.Module;

public abstract class Gyro extends Module {
    private boolean rotating = false;
    private boolean direction = false;

    public boolean isRotating() {
        return this.rotating && direction;
    }

    public boolean isDirectionCW() {
        return this.direction;
    }

    public void setRotating(boolean state) {
        this.rotating = state;
    }

    public void setDirectionCW() {
        this.direction = true;
    }

    public void setDirectionCCW() {
        this.direction = false;
    }
}
