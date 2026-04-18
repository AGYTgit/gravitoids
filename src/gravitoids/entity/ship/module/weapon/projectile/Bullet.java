package gravitoids.entity.ship.module.weapon.projectile;

import java.awt.Graphics2D;

import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class Bullet extends Projectile {
    private static final Img IMG = new Img("/resources/sprites/projectile/bullet.png");

    private final double damageMultiplyer;

    private double rotation;

    private double health;

    public Bullet(Vec2 position, Vec2 velocity, Vec2 size, double mass, double health, double damageMultiplyer, double gravityMultiplyer) {
        super(createPCore(position, velocity, size, mass));
        IMG.rescale(size);
        this.health = health;
        this.damageMultiplyer = damageMultiplyer;
        this.getPCore().setGravityMultiplier(gravityMultiplyer);

        this.setCollidable(true);
    }

    private static PCore createPCore(Vec2 position, Vec2 velocity, Vec2 size, double mass) {
        return new PCore(position, velocity, size, mass);
    }

    @Override
    public void draw(Graphics2D g2d) {
        IMG.draw(g2d, this.getPCore().getPosition(), rotation);
    }

	@Override
	public void update() {
        super.update();
        this.getPCore().update();
        this.rotate();
	}

    @Override
    public double getDamageMultiplyer() {
        return this.damageMultiplyer;
    }

    private void rotate() {
        Vec2 velocity = this.getPCore().getVelocity();
        if (velocity.norm() == 0) {
            return;
        }

        this.rotation = velocity.toRadians();
    }

	@Override
	public void takeDamage(double value) {
        this.health -= value;
        System.out.printf("bull health: %f\n", this.health);
	}

	@Override
	public boolean isAlive() {
        return this.health > 0;
	}
}
