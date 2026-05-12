package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.Entity;

import java.util.function.Consumer;

import gravitoids.entity.ship.ICostsEnergy;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.weapon.projectile.Bullet;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;
import gravitoids.math.Vec2;

/**
 * Moderately strong weapon with moderate energy cost, shoots multiple projectiles
 */
public final class ShrapnelCannon extends Weapon implements ICostsEnergy {
    private static final double BULLET_GRAVITY_MULTIPLYER = 2;
    private static final double BULLET_DAMAGE_MULTIPLYER = 150;

    private static final double BULLET_MASS = 0.1;
    private static final double BULLET_VELOCITY = 12;
    private static final double BULLET_HEALTH = 1;
    private static final Vec2 BULLET_SIZE = new Vec2(8, 16);
    private static final double BULLET_SPAWN_OFFSET = 10;

    private static final double SHRAPNEL_OFFSET_RAD = Math.PI / 18;
    private static final int SHRAPNEL_COUNT = 3;

    private static final double ENERGY_COST = 0.2 * (SHRAPNEL_COUNT + 1);
    private static final String NAME = "Shrapnel Cannon";

    private boolean canShoot = true;

    private Ship ship;
    private Consumer<Entity> entityAdder;

    /**
     * Creates a new Weapon with a given ship, shipController and entityAdder
     */
    public ShrapnelCannon(Ship ship, ShipController shipController, Consumer<Entity> entityAdder) {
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
    }

    @Override
    protected void shoot() {
        for (int i = -SHRAPNEL_COUNT / 2; i < SHRAPNEL_COUNT / 2 + 1; ++i) {
            this.entityAdder.accept((Entity)this.createProjectile(i * SHRAPNEL_OFFSET_RAD));
        }
    }

    @Override
    protected Projectile createProjectile(double offsetRad) {
        Vec2 posDirection = new Vec2(
                Math.cos(this.ship.getRotation() + offsetRad * 2),
                Math.sin(this.ship.getRotation() + offsetRad * 2));
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation() + offsetRad),
                Math.sin(this.ship.getRotation() + offsetRad));
        Vec2 position = this.ship.getPCore().getPosition().add(posDirection.mul(BULLET_SPAWN_OFFSET));
        Vec2 velocity = this.ship.getPCore().getVelocity().add(direction.mul(BULLET_VELOCITY));
        return (Projectile)new Bullet(position, velocity, BULLET_SIZE, BULLET_MASS, BULLET_HEALTH, BULLET_DAMAGE_MULTIPLYER, BULLET_GRAVITY_MULTIPLYER);
    }
}
