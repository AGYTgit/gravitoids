package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.Entity;

import java.util.function.Consumer;

import gravitoids.entity.ship.CostsEnergy;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.weapon.projectile.Bullet;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;
import gravitoids.math.Vec2;

public final class KineticAccelerator extends Weapon implements CostsEnergy {
    private static final double BULLET_GRAVITY_MULTIPLYER = 2;
    private static final double BULLET_DAMAGE_MULTIPLYER = 150;

    private static final double BULLET_MASS = 0.1;
    private static final double BULLET_VELOCITY = 12;
    private static final double BULLET_HEALTH = 1;
    private static final Vec2 BULLET_SIZE = new Vec2(8, 16);
    private static final double BULLET_SPAWN_OFFSET = 10;

    private static final int AMMO_CAPACITY = 10;
    private static final double FIRE_RATE = 5;
    private static final double ENERGY_COST = 0.2;
    private static final String NAME = "Kinetic Accelerator";

    private boolean canShoot = true;
    private int ammo = AMMO_CAPACITY;

    private double lastTimeFired = 0;

    private Ship ship;
    private Consumer<Entity> entityAdder;

    public KineticAccelerator(Ship ship, ShipController shipController, Consumer<Entity> entityAdder) {
        super(NAME, shipController);
        this.ship = ship;
        this.entityAdder = entityAdder;
    }

    @Override
    public double getEnergyCost() {
        return ENERGY_COST;
    }

    @Override
    public void update() {
        if (this.canShoot) {
            this.setActive(this.getShipController().isSpace());
        } else if (!this.getShipController().isSpace()) {
            this.canShoot = true;
        }
        super.update();
        this.setActive(false);
    }

    @Override
    protected void action() {
        if (this.getShipController().getBattery().getCapacity() < ENERGY_COST) {
            return;
        }
        this.getShipController().getBattery().drainCapacity(ENERGY_COST);

        this.shoot();
        this.canShoot = false;
    }

    @Override
    protected void passiveAction() {
        if (this.ammo < AMMO_CAPACITY) {
            System.out.println("reload"); // NOTE: placeholder
            this.ammo = AMMO_CAPACITY;
        }
    }

    @Override
    protected void shoot() {
        this.entityAdder.accept((Entity) this.createProjectile());
    }

    @Override
    protected Projectile createProjectile() {
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation())
        ).normalize();
        Vec2 position = this.ship.getPCore().getPosition().add(direction.mul(BULLET_SPAWN_OFFSET));
        Vec2 velocity = this.ship.getPCore().getVelocity().add(direction.mul(BULLET_VELOCITY));
        return (Projectile) new Bullet(position, velocity, BULLET_SIZE, BULLET_MASS, BULLET_HEALTH, BULLET_DAMAGE_MULTIPLYER, BULLET_GRAVITY_MULTIPLYER);
    }
}
