package gravitoids.entity.ship.module.weapon;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.Entity;
import gravitoids.entity.asteroid.NormalAsteroid;

import java.util.function.Consumer;

import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.module.UsesEnergy;
import gravitoids.math.Vec2;

public final class KineticAccelerator extends Weapon implements UsesEnergy {
    private static final int DAMAGE = 1;
    private static final int AMMO_CAPACITY = 10;
    private static final double FIRE_RATE = 5;
    private static final double RELOAD_SPEED = 0.5;
    private static final double ENERGY_DRAW = 3;
    private static final String name = "Kinetic Accelerator";

    private boolean canShoot = true;
    private int ammo = AMMO_CAPACITY;

    private double lastTimeFired = 0;

    private Ship ship;
    private Consumer<Entity> entityAdder;

    public KineticAccelerator(Ship ship, ShipController shipController, Consumer<Entity> entityAdder) {
        super(name, shipController);
        this.ship = ship;
        this.entityAdder = entityAdder;
    }

    @Override
    public double getEnergyDrain() {
        return ENERGY_DRAW;
    }

    @Override
    public void update() {
        if (this.canShoot) {
            this.setActive(this.getModuleController().isSpace());
        } else if (!this.getModuleController().isSpace()) {
            this.canShoot = true;
        }
        super.update();
        this.setActive(false);
    }

    @Override
    protected void action() {
        if (this.ammo > 0) {
            this.shoot();
            this.ammo--;
            this.canShoot = false;
        }
    }

    @Override
    protected void passiveAction() {
        if (this.ammo < AMMO_CAPACITY) {
            System.out.println("reload"); // NOTE: placeholder
            this.ammo = AMMO_CAPACITY;
        }
    }

    private void shoot() {
        Vec2 position = this.ship.getPCore().getPosition();
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation())
        ).normalize().mul(5);
        Vec2 velocity = direction.mul(3);
        this.entityAdder.accept(new NormalAsteroid(position.add(direction), velocity, 20));
    }
}
