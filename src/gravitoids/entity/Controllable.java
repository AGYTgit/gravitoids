package gravitoids.entity;

public interface Controllable {
    public void setUp(boolean state);
    public void setDown(boolean state);
    public void setLeft(boolean state);
    public void setRight(boolean state);
    public void setSpace(boolean state);
    public void setSpecial(boolean state);
}
