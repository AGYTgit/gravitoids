package gravitoids.entity;

/**
 * Provides methods used by the ShipKeyAdapter for player input
 */
public interface Controllable {
    /**
     * Sets internal state for key Up being pressed
     */
    public void setUp(boolean state);
    /**
     * Sets internal state for key Down being pressed
     */
    public void setDown(boolean state);
    /**
     * Sets internal state for key Left being pressed
     */
    public void setLeft(boolean state);
    /**
     * Sets internal state for key Right being pressed
     */
    public void setRight(boolean state);
    /**
     * Sets internal state for key Space being pressed
     */
    public void setSpace(boolean state);
    /**
     * Sets internal state for key Special being pressed
     */
    public void setSpecial(boolean state);
}
