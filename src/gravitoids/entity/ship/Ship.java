package gravitoids.entity.ship;

import java.awt.Graphics2D;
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
    private static final Img IMG_SHIP = new Img("/resources/sprites/ship.png");
    private static final Img IMG_SHIP_THRUSTER_CENTER = new Img("/resources/sprites/ship-thruster-center.png");
    private static final Img IMG_SHIP_THRUSTER_LEFT = new Img("/resources/sprites/ship-thruster-left.png");
    private static final Img IMG_SHIP_THRUSTER_RIGHT = new Img("/resources/sprites/ship-thruster-right.png");
    static {
        int size = 30;
        IMG_SHIP.rescale(size, size);
        IMG_SHIP_THRUSTER_CENTER.rescale(size, size);
        IMG_SHIP_THRUSTER_LEFT.rescale(size, size);
        IMG_SHIP_THRUSTER_RIGHT.rescale(size, size);
    }

    private static final double MASS = 10;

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
        Vec2 size = new Vec2(IMG_SHIP.getWidth(), IMG_SHIP.getHeight());
        return new PCore(screenCenter, size, MASS);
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
        IMG_SHIP.draw(g2d, this.getPCore().getPosition(), rotation);

        if (this.shipController.isUp()) {
            IMG_SHIP_THRUSTER_CENTER.draw(g2d, this.getPCore().getPosition(), rotation);
        }

        if (this.shipController.isLeft()) {
            IMG_SHIP_THRUSTER_LEFT.draw(g2d, this.getPCore().getPosition(), rotation);
        }

        if (this.shipController.isRight()) {
            IMG_SHIP_THRUSTER_RIGHT.draw(g2d, this.getPCore().getPosition(), rotation);
        }
    }

    @Override
    public void update() {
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
