package gravitoids.entity;

/**
 * Provides methods used by the ShipKeyAdapter for player input
 */
public interface Controllable {
    /**
     * Sets internal state for key Up being pressed
     */
    void setUp(boolean state);
    /**
     * Sets internal state for key Down being pressed
     */
    void setDown(boolean state);
    /**
     * Sets internal state for key Left being pressed
     */
    void setLeft(boolean state);
    /**
     * Sets internal state for key Right being pressed
     */
    void setRight(boolean state);
    /**
     * Sets internal state for key Space being pressed
     */
    void setSpace(boolean state);
    /**
     * Sets internal state for key Special being pressed
     */
    void setSpecial(boolean state);
}
