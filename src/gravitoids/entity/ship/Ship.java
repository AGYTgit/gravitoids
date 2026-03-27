package gravitoids.entity.ship;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;

import gravitoids.entity.Controllable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.module.battery.Battery;
import gravitoids.entity.ship.module.battery.FluxCell;
import gravitoids.entity.ship.module.gyro.Gyro;
import gravitoids.entity.ship.module.shield.Shield;
import gravitoids.entity.ship.module.stabilizer.InertialDampener;
import gravitoids.entity.ship.module.stabilizer.Stabilizer;
import gravitoids.entity.ship.module.thruster.Afterburner;
import gravitoids.entity.ship.module.thruster.Thruster;
import gravitoids.entity.ship.module.weapon.Weapon;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

// public abstract class Ship extends Entity implements Renderable, Controllable, Damageable {
public final class Ship extends Entity implements Renderable, Controllable {
    private static Img img = new Img("/resources/sprites/ship.png");

    private Battery battery;
    private Thruster thruster;
    private Stabilizer stabilizer;
    private Gyro gyro;
    private Weapon weapon;
    private Shield shield;

    private double rotation = Math.PI * 1.5;

    public Ship(Vec2 screenSize) {
        super(createPCore(screenSize));
        img.rescale(20, 20);

        this.battery = new FluxCell(this);
        this.thruster = new Afterburner(this);
        this.stabilizer = new InertialDampener(this);
        this.gyro = new LightFlywheel(this);
        this.weapon = new KinecitAccelerator(this);
        this.shield = new FluxArray(this);
    }

    private static PCore createPCore(Vec2 screenSize) {
        Vec2 screenCenter = screenSize.div(2);
        Vec2 size = new Vec2(img.getWidth(), img.getHeight());
        double mass = 20;
        return new PCore(screenCenter, size, mass);
    }

    public double getRotation() {
        return this.rotation;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    @Override
    public void draw(Graphics2D g2d) {
        Vec2 position = this.getPCore().getPosition();
        Vec2 size = this.getPCore().getSize();

        int drawX = (int) (position.getX() - size.getX() / 2);
        int drawY = (int) (position.getY() - size.getY() / 2);

        AffineTransform transform = AffineTransform.getTranslateInstance(drawX, drawY);
        transform.rotate(rotation + Math.PI * 0.5, size.getX() / 2, size.getY() / 2);

        g2d.drawImage(img.getBufferedImage(), transform, null);
    }

    @Override
    public void update(ArrayList<Entity> entities) {
        this.battery.action();
        this.thruster.action();
        this.stabilizer.action();
        this.gyro.action();
        this.weapon.action();
        this.shield.action();

        this.getPCore().update();
    }


    // @Override
    // public boolean isThrusting() { return this.thruster.isActive(); }
    // @Override
    // public boolean isBraking() { return this.stabilizer.isActive(); }
    // @Override
    // public boolean isRotatingCW() { return this.gyro.isRotatingCW(); }
    // @Override
    // public boolean isRotatingCCW() { return this.gyro.isRotatingCCW(); }
    // @Override
    // public boolean isShooting() { return this.weapon.isShooting(); }

    @Override
    public void setThrusting(boolean state) { this.thruster.setActive(state); }
    @Override
    public void setBraking(boolean state) { this.stabilizer.setActive(state); }
    @Override
    public void setRotatingCW(boolean state) { this.gyro.setRotating(state); this.gyro.setDirectionCW(); }
    @Override
    public void setRotatingCCW(boolean state) { this.gyro.setRotating(state); this.gyro.setDirectionCW(); }
    @Override
    public void setShooting(boolean state) { this.weapon.setShooting(state); }
}
