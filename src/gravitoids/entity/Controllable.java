package gravitoids.entity;

public interface Controllable {
    // public boolean isThrusting();
    // public boolean isBraking();
    // public boolean isRotatingCW();
    // public boolean isRotatingCCW();
    // public boolean isShooting();

    public void setThrusting(boolean state);
    public void setBraking(boolean state);
    public void setRotatingCW(boolean state);
    public void setRotatingCCW(boolean state);
    public void setShooting(boolean state);
}
