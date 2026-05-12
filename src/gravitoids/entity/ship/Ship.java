package gravitoids.entity.ship;

import java.awt.Graphics2D;
import java.util.function.Consumer;

import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.core.ScreenSize;
import gravitoids.entity.Damageable;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.module.battery.FluxCell;
import gravitoids.entity.ship.module.gyro.LightFlywheel;
import gravitoids.entity.ship.module.shield.FluxArray;
import gravitoids.entity.ship.module.stabilizer.InertialDampener;
import gravitoids.entity.ship.module.thruster.Afterburner;
import gravitoids.entity.ship.module.weapon.KineticAccelerator;
import gravitoids.entity.ship.ui.ShipUi;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

/**
 * Entity controlled by the player
 */
public final class Ship extends Entity implements Renderable, Damageable {
    private static final Img IMG_SHIP = new Img("/resources/sprites/ship/ship.png");
    private static final Img IMG_SHIP_THRUSTER_CENTER = new Img("/resources/sprites/ship/ship-thruster-center.png");
    private static final Img IMG_SHIP_THRUSTER_LEFT = new Img("/resources/sprites/ship/ship-thruster-left.png");
    private static final Img IMG_SHIP_THRUSTER_RIGHT = new Img("/resources/sprites/ship/ship-thruster-right.png");
    private static final int IMG_SIZE = 30;
    static {
        IMG_SHIP.rescale(IMG_SIZE, IMG_SIZE);
        IMG_SHIP_THRUSTER_CENTER.rescale(IMG_SIZE, IMG_SIZE);
        IMG_SHIP_THRUSTER_LEFT.rescale(IMG_SIZE, IMG_SIZE);
        IMG_SHIP_THRUSTER_RIGHT.rescale(IMG_SIZE, IMG_SIZE);
    }

    private static final double MASS = 10;

    private final ShipController sc = new ShipController();
    private final ShipUi ui;

    private double rotation = Math.PI * 1.5;

    /**
     * Creates a new Ship with a given method for adding new Projectiles (used by it's weapon module)
     */
    public Ship(Consumer<Entity> entityAdder) {
        super(createPCore());

        this.sc.setBattery(new FluxCell(this.sc));
        this.sc.setThruster(new Afterburner(this, this.sc));
        this.sc.setStabilizer(new InertialDampener(this, this.sc));
        this.sc.setGyro(new LightFlywheel(this, this.sc));
        this.sc.setWeapon(new KineticAccelerator(this, this.sc, entityAdder));
        // this.sc.setWeapon(new ShrapnelCannon(this, this.sc, entityAdder));
        // this.sc.setWeapon(new MissileEjector(this, this.sc, entityAdder));
        this.sc.setShield(new FluxArray(this.sc));

        this.sc.setPowerUp(this.sc.getPossiblePowerUps().get(0));

        this.ui = new ShipUi(this.sc);
    }

    private static PCore createPCore() {
        Vec2 screenCenter = ScreenSize.getSize().div(2);
        Vec2 size = new Vec2(IMG_SIZE, IMG_SIZE);
        return new PCore(screenCenter, size, MASS);
    }

    /**
     * Gets shipController
     */
    public ShipController getShicController() {
        return this.sc;
    }

    /**
     * Gets rotation
     */
    public double getRotation() {
        return this.rotation;
    }

    /**
     * Sets rotation
     */
    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    @Override
    public void draw(Graphics2D g2d) {
        this.drawShip(g2d);
    }

    /**
     * Draws ship's ui
     */
    public void drawUi(Graphics2D g2d) {
        this.ui.draw(g2d);
    }

    private void drawShip(Graphics2D g2d) {
        IMG_SHIP.draw(g2d, this.getPCore().getPosition(), this.rotation);

        if (this.sc.isUp()) {
            IMG_SHIP_THRUSTER_CENTER.draw(g2d, this.getPCore().getPosition(), this.rotation);
        }
        if (this.sc.isLeft()) {
            IMG_SHIP_THRUSTER_LEFT.draw(g2d, this.getPCore().getPosition(), this.rotation);
        } else if (this.sc.isRight()) {
            IMG_SHIP_THRUSTER_RIGHT.draw(g2d, this.getPCore().getPosition(), this.rotation);
        }
    }

    @Override
    public void update() {
        super.update();
        this.getPCore().update();
        this.sc.update();
        this.ui.update();
    }

    @Override
    public void takeDamage(double value) {
        this.sc.getShield().takeDamage(value);
    }

    @Override
    public boolean isAlive() {
        return this.sc.getShield().getHealthCapacity() > 0;
    }
}
