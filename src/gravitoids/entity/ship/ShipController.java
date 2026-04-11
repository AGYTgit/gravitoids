package gravitoids.entity.ship;

import gravitoids.entity.Controllable;
import gravitoids.entity.ship.module.battery.Battery;
import gravitoids.entity.ship.module.gyro.Gyro;
import gravitoids.entity.ship.module.shield.Shield;
import gravitoids.entity.ship.module.stabilizer.Stabilizer;
import gravitoids.entity.ship.module.thruster.Thruster;
import gravitoids.entity.ship.module.weapon.Weapon;

public final class ShipController implements Controllable {
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;
    private boolean space;
    private boolean special;

    private Battery battery;
    private Thruster thruster;
    private Stabilizer stabilizer;
    private Gyro gyro;
    private Weapon weapon;
    private Shield shield;

    public ShipController() {}

    @Override
    public void setUp(boolean state) { this.up = state; }
    @Override
    public void setDown(boolean state) { this.down = state; }
    @Override
    public void setLeft(boolean state) { this.left = state; }
    @Override
    public void setRight(boolean state) { this.right = state; }
    @Override
    public void setSpace(boolean state) { this.space = state; }
    @Override
    public void setSpecial(boolean state) { this.special = state; }

    public boolean isUp() { return up; }
    public boolean isDown() { return down; }
    public boolean isLeft() { return left; }
    public boolean isRight() { return right; }
    public boolean isSpace() { return space; }
    public boolean isSpecial() { return special; }

    // public boolean isBatteryActive() { return this.battery.isActive(); }
    // public boolean isThrusterActive() { return this.thruster.isActive(); }
    // public boolean isStabilizerActive() { return this.stabilizer.isActive(); }
    // public boolean isGyroActive() { return this.gyro.isActive(); }
    // public boolean isWeaponActive() { return this.weapon.isActive(); }
    // public boolean isShieldActive() { return this.shield.isActive(); }

    public void setBattery(Battery battery) { this.battery = battery; }
	public void setThruster(Thruster thruster) { this.thruster = thruster; }
	public void setStabilizer(Stabilizer stabilizer) { this.stabilizer = stabilizer; }
	public void setGyro(Gyro gyro) { this.gyro = gyro; }
	public void setWeapon(Weapon weapon) { this.weapon = weapon; }
	public void setShield(Shield shield) { this.shield = shield; }

    public Shield getShield() {
        return this.shield;
    }

    public void update() {
        this.battery.update();
        this.thruster.update();
        this.stabilizer.update();
        this.gyro.update();
        this.weapon.update();
        this.shield.update();
    }
}
