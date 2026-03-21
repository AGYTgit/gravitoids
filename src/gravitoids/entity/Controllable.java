package gravitoids.entity;

public interface Controllable {
    public boolean isThrusting();
    public boolean isBraking();
    public boolean isRotatingCW();
    public boolean isRotatingCCW();
    public boolean isShooting();

    public void setThrust(boolean state);
    public void setBrake(boolean state);
    public void setRotateCW(boolean state);
    public void setRotateCCW(boolean state);
    public void setShoot(boolean state);
}
