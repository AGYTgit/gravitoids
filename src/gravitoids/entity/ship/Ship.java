package gravitoids.entity.ship;

import gravitoids.entity.physics.PCore;
import gravitoids.entity.Renderable;
import gravitoids.entity.Controllable;
import gravitoids.entity.Entity;

public abstract class Ship extends Entity implements Renderable, Controllable {
    private boolean thrusting = false;
    private boolean braking = false;
    private boolean rotatingCW = false;
    private boolean rotatingCCW = false;
    private boolean shooting = false;

    public Ship(PCore pCore) {
        super(pCore);
    }

    @Override
    public boolean isThrusting() { return this.thrusting; }
    @Override
    public boolean isBraking() { return this.braking; }
    @Override
    public boolean isRotatingCW() { return this.rotatingCW; }
    @Override
    public boolean isRotatingCCW() { return this.rotatingCCW; }
    @Override
    public boolean isShooting() { return this.shooting; }

    @Override
    public void setThrust(boolean state) { this.thrusting = state; }
    @Override
    public void setBrake(boolean state) { this.braking = state; }
    @Override
    public void setRotateCW(boolean state) { this.rotatingCW = state; }
    @Override
    public void setRotateCCW(boolean state) { this.rotatingCCW = state; }
    @Override
    public void setShoot(boolean state) { this.shooting = state; }
}
