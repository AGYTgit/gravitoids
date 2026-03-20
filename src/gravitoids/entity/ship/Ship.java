package gravitoids.entity.ship;

import gravitoids.entity.physics.PCore;
import gravitoids.entity.Renderable;
import gravitoids.entity.Entity;

public abstract class Ship extends Entity implements Renderable {
    private boolean thrusting = false;
    private boolean braking = false;
    private boolean rotatingCW = false;
    private boolean rotatingCCW = false;
    private boolean shooting = false;

    public Ship(PCore pCore) {
        super(pCore);
    }

    protected boolean isThrusting() {
        return this.thrusting;
    }
    protected boolean isBraking() {
        return this.braking;
    }
    protected boolean isRotatingCW() {
        return this.rotatingCW;
    }
    protected boolean isRotatingCCW() {
        return this.rotatingCCW;
    }
    protected boolean isShooting() {
        return this.shooting;
    }

    public void thrust(boolean state) {
        this.thrusting = state;
    }
    public void brake(boolean state) {
        this.braking = state;
    }
    public void rotateCW(boolean state) {
        this.rotatingCW = state;
    }
    public void rotateCCW(boolean state) {
        this.rotatingCCW = state;
    }
    public void shoot(boolean state) {
        this.shooting = state;
    }
}
