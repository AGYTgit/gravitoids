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

    public boolean isUp() {
        return this.up;
    }

    public boolean isDown() {
        return this.down;
    }

    public boolean isLeft() {
        return this.left && !(this.left && this.right);
    }

    public boolean isRight() {
        return this.right && !(this.left && this.right);
    }

    public boolean isSpace() {
        return this.space;
    }

    public boolean isSpecial() {
        return this.special;
    }

    public void setBattery(Battery battery) {
        this.battery = battery;
    }

    public void setThruster(Thruster thruster) {
        this.thruster = thruster;
    }

    public void setStabilizer(Stabilizer stabilizer) {
        this.stabilizer = stabilizer;
    }

    public void setGyro(Gyro gyro) {
        this.gyro = gyro;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void setShield(Shield shield) {
        this.shield = shield;
    }

    public void addPowerUp(PowerUp powerUp) {
        this.possiblePowerUps.add(powerUp);
    }

    public void setPowerUp(PowerUp powerUp) {
        this.powerUp = powerUp;
    }

    public Battery getBattery() {
        return this.battery;
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

    public Shield getShield() {
        return this.shield;
    }

    public ArrayList<PowerUp> getPossiblePowerUps() {
        return this.possiblePowerUps;
    }

    public PowerUp getPowerUp() {
        return this.powerUp;
    }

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
