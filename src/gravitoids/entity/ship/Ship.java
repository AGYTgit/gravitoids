package gravitoids.entity.ship;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.function.Consumer;

import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.Damageable;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.module.battery.FluxCell;
import gravitoids.entity.ship.module.gyro.LightFlywheel;
import gravitoids.entity.ship.module.shield.FluxArray;
import gravitoids.entity.ship.module.stabilizer.InertialDampener;
import gravitoids.entity.ship.module.thruster.Afterburner;
import gravitoids.entity.ship.module.weapon.KineticAccelerator;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class Ship extends Entity implements Renderable, Damageable {
    private static final Img IMG = new Img("/resources/sprites/ship.png");
    static { IMG.rescale(20, 20); }

    private final ShipController shipController = new ShipController();
    private double rotation = Math.PI * 1.5;

    public Ship(Vec2 screenSize, Consumer<Entity> entityAdder) {
        super(createPCore(screenSize));

        this.setCollidable(true);

        this.shipController.setBattery(new FluxCell(this, this.shipController)); // NOTE: temporary
        this.shipController.setThruster(new Afterburner(this, this.shipController));
        this.shipController.setStabilizer(new InertialDampener(this, this.shipController));
        this.shipController.setGyro(new LightFlywheel(this, this.shipController));
        this.shipController.setWeapon(new KineticAccelerator(this, this.shipController, entityAdder));
        this.shipController.setShield(new FluxArray(this, this.shipController));
    }

    private static PCore createPCore(Vec2 screenSize) {
        Vec2 screenCenter = screenSize.div(2);
        Vec2 size = new Vec2(IMG.getWidth(), IMG.getHeight());
        double mass = 20;
        return new PCore(screenCenter, size, mass);
    }

    public ShipController getShicController() {
        return this.shipController;
    }

    public double getRotation() {
        return this.rotation;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    @Override
    public void draw(Graphics2D g2d) {
        BufferedImage rotated = IMG.getRotated(this.rotation);
        Vec2 position = this.getPCore().getPosition();
        g2d.drawImage(rotated, (int) position.getX(), (int) position.getY(), null);
    }

    @Override
    public void update(ArrayList<Entity> entities) {
        this.getPCore().update();
        this.shipController.update();
    }

    @Override
    public void takeDamage(double value) {
        this.shipController.getShield().takeDamage(value);
        System.out.printf("ship health: %f, ", this.shipController.getShield().getHealthCapacity());
        System.out.printf("ship shield: %f\n", this.shipController.getShield().getShieldCapacity());
    }

    @Override
    public boolean isAlive() {
        return this.shipController.getShield().getHealthCapacity() > 0;
    }
}
