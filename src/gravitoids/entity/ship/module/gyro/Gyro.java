package gravitoids.entity.ship.module.gyro;

import gravitoids.entity.ship.ModuleController;
import gravitoids.entity.ship.module.Module;

public abstract class Gyro extends Module {
    private boolean rotating = false;
    private boolean direction = false;

    protected Gyro(ModuleController moduleController) {
        super(moduleController);
    }

    protected boolean isRotating() {
        return this.rotating && direction;
    }

    protected boolean isDirectionCW() {
        return this.direction;
    }

    protected void setRotating(boolean state) {
        this.rotating = state;
    }

    protected void setDirectionCW() {
        this.direction = true;
    }

    protected void setDirectionCCW() {
        this.direction = false;
    }
}
