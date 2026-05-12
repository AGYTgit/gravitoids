package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.core.Game;
import gravitoids.entity.Entity;

import java.util.function.Consumer;

import gravitoids.entity.ship.ICostsEnergy;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.weapon.projectile.Missile;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;
import gravitoids.math.Vec2;

/**
 * Very strong weapon with high energy cost and guided missiles
 */
public final class MissileEjector extends Weapon implements ICostsEnergy {
    private static final double MISSILE_GRAVITY_MULTIPLYER = 2;
    private static final double MISSILE_DAMAGE_MULTIPLYER = 250;

    private static final double MISSILE_MASS = 0.1;
    private static final double MISSILE_VELOCITY = 8;
    private static final double MISSILE_HEALTH = 1;
    private static final Vec2 MISSILE_SIZE = new Vec2(8, 16);
    private static final double MISSILE_SPAWN_OFFSET = 10;
    private static final double SHOOT_DIRECTION = 0;

    private static final double ENERGY_COST = 0.8;
    private static final String NAME = "Missile Ejector";

    private boolean canShoot = true;

    private Ship ship;
    private Consumer<Entity> entityAdder;

    /**
     * Creates a new Weapon with a given ship, shipController and entityAdder
     */
    public MissileEjector(Ship ship, ShipController shipController, Consumer<Entity> entityAdder) {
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
        this.entityAdder.accept((Entity)this.createProjectile(SHOOT_DIRECTION));
    }

    @Override
    protected Projectile createProjectile(double offsetRad) {
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation())
        );
        Vec2 position = this.ship.getPCore().getPosition().add(direction.mul(MISSILE_SPAWN_OFFSET));
        Vec2 velocity = this.ship.getPCore().getVelocity().add(direction.mul(MISSILE_VELOCITY));
        return (Projectile)new Missile(this.getTargetEntity(), position, velocity, MISSILE_SIZE, MISSILE_MASS, MISSILE_HEALTH, MISSILE_DAMAGE_MULTIPLYER, MISSILE_GRAVITY_MULTIPLYER);
    }

    private Entity getTargetEntity() {
        Vec2 shipDirection = new Vec2(
                Math.cos(Game.getShip().getRotation()),
                Math.sin(Game.getShip().getRotation()));
        Vec2 trackingSource = Game.getShip().getPCore().getPosition().add(shipDirection.mul(50));

        double minDistance = Double.MAX_VALUE;
        Entity closestEntity = null;
        for (int i = 0; i < Game.getEntities().size(); ++i) {
            Entity e = Game.getEntities().get(i);
            if (e == null) {
                continue;
            }
            if (e instanceof Ship) {
                continue;
            }
            if (e instanceof Projectile) {
                continue;
            }
            double distance = e.getPCore().getPosition().sub(trackingSource).norm();
            if (distance < minDistance) {
                minDistance = distance;
                closestEntity = e;
            }
        }
        return closestEntity;
    }
}
