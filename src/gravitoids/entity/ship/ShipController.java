package gravitoids.entity.ship;

import java.util.ArrayList;

import gravitoids.entity.Controllable;
import gravitoids.entity.ship.module.battery.Battery;
import gravitoids.entity.ship.module.gyro.Gyro;
import gravitoids.entity.ship.module.shield.Shield;
import gravitoids.entity.ship.module.stabilizer.Stabilizer;
import gravitoids.entity.ship.module.thruster.Thruster;
import gravitoids.entity.ship.module.weapon.Weapon;
import gravitoids.entity.ship.powerUp.PowerUp;

/**
 * Controlls the ship and it's modules, based on player's inputs
 */
public final class ShipController implements Controllable {
    private boolean up = false;
    private boolean down = false;
    private boolean left = false;
    private boolean right = false;
    private boolean space = false;
    private boolean special = false;

    private Battery battery;
    private Thruster thruster;
    private Stabilizer stabilizer;
    private Gyro gyro;
    private Weapon weapon;
    private Shield shield;

    private final ArrayList<PowerUp> possiblePowerUps = new ArrayList<>();
    private PowerUp powerUp;

    /**
     * Creates a new ShipController
     */
    public ShipController() {
    }

    @Override
    public void setUp(boolean state) {
        this.up = state;
    }

    @Override
    public void setDown(boolean state) {
        this.down = state;
    }

    @Override
    public void setLeft(boolean state) {
        this.left = state;
    }

    @Override
    public void setRight(boolean state) {
        this.right = state;
    }

    @Override
    public void setSpace(boolean state) {
        this.space = state;
    }

    @Override
    public void setSpecial(boolean state) {
        this.special = state;
    }

    /**
     * Gets Up key being pressed state
     */
    public boolean isUp() {
        return this.up;
    }

    /**
     * Gets Down key being pressed state
     */
    public boolean isDown() {
        return this.down;
    }

    /**
     * Gets Left key being pressed state (exclusive with Right key)
     */
    public boolean isLeft() {
        return this.left && !(this.left && this.right);
    }

    /**
     * Gets Right key being pressed state (exclusive with Left key)
     */
    public boolean isRight() {
        return this.right && !(this.left && this.right);
    }

    /**
     * Gets Space key being pressed state
     */
    public boolean isSpace() {
        return this.space;
    }

    /**
     * Gets Special key being pressed state
     */
    public boolean isSpecial() {
        return this.special;
    }

    /**
     * Sets ship's Battery
     */
    public void setBattery(Battery battery) {
        this.battery = battery;
    }

    /**
     * Sets ship's Thruster
     */
    public void setThruster(Thruster thruster) {
        this.thruster = thruster;
    }

    /**
     * Sets ship's Stabilizer
     */
    public void setStabilizer(Stabilizer stabilizer) {
        this.stabilizer = stabilizer;
    }

    /**
     * Sets ship's Gyro
     */
    public void setGyro(Gyro gyro) {
        this.gyro = gyro;
    }

    /**
     * Sets ship's Weapon
     */
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Sets ship's Shield
     */
    public void setShield(Shield shield) {
        this.shield = shield;
    }

    /**
     * Adds a powerUp to a list of allowed powerUps
     */
    public void addPowerUp(PowerUp powerUp) {
        this.possiblePowerUps.add(powerUp);
    }

    /**
     * Sets which powerUp is being used
     */
    public void setPowerUp(PowerUp powerUp) {
        this.powerUp = powerUp;
    }

    /**
     * Sets battery
     */
    public Battery getBattery() {
        return this.battery;
    }

    /**
     * Sets weapon
     */
    public Weapon getWeapon() {
        return this.weapon;
    }

    /**
     * Sets shield
     */
    public Shield getShield() {
        return this.shield;
    }

    /**
     * Gets possiblePowerUps
     */
    public ArrayList<PowerUp> getPossiblePowerUps() {
        return this.possiblePowerUps;
    }

    /**
     * Gets powerUp which is set to be used
     */
    public PowerUp getPowerUp() {
        return this.powerUp;
    }

    /**
     * Update all modules and powerUp
     */
    public void update() {
        this.battery.update();
        this.thruster.update();
        this.stabilizer.update();
        this.gyro.update();
        this.weapon.update();
        this.shield.update();

        if (this.powerUp == null) {
            return;
        }
        this.powerUp.update();
    }
}
