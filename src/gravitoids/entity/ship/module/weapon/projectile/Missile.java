package gravitoids.entity.ship.module.weapon.projectile;

import java.awt.Graphics2D;

import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class Missile extends Projectile {
    private static final Img IMG = new Img("/resources/sprites/projectile/bullet.png");

    private static final double SPEED = 0.4;
    private static final double ROTATIAN_SPEED = Math.PI / 120;

    private final double damageMultiplyer;

    private double rotation;
    private double health;

    private Entity targetEntity;

    public Missile(Entity targetEntity, Vec2 position, Vec2 velocity, Vec2 size, double mass, double health,
            double damageMultiplyer,
            double gravityMultiplyer) {
        super(createPCore(position, velocity, size, mass));
        IMG.rescale(size);
        this.targetEntity = targetEntity;
        this.health = health;
        this.damageMultiplyer = damageMultiplyer;
        this.getPCore().setGravityMultiplier(gravityMultiplyer);
    }

    private static PCore createPCore(Vec2 position, Vec2 velocity, Vec2 size, double mass) {
        return new PCore(position, velocity, size, mass);
    }

    @Override
    public void draw(Graphics2D g2d) {
        IMG.draw(g2d, this.getPCore().getPosition(), this.rotation);
    }

    @Override
    public void update() {
        super.update();
        this.trackTarget();
        this.getPCore().update();
        this.rotateSprite();
    }

    @Override
    public double getDamageMultiplyer() {
        return this.damageMultiplyer;
    }

    @Override
    public void takeDamage(double value) {
        this.health -= value;
    }

    @Override
    public boolean isAlive() {
        return this.health > 0;
    }

    private void rotateSprite() {
        Vec2 velocity = this.getPCore().getVelocity();
        if (velocity.norm() == 0) {
            return;
        }

        this.rotation = velocity.toRadians();
    }

    private void trackTarget() {
        if (this.targetEntity instanceof Damageable damageableTargetEntity) {
            if (!damageableTargetEntity.isAlive()) {
                this.targetEntity = null;
            }
        }
        if (this.targetEntity == null) {
            return;
        }

        Vec2 currentVelocity = this.getPCore().getVelocity();
        double currentAngle = currentVelocity.toRadians();

        Vec2 targetPos = this.targetEntity.getPCore().getPosition();
        Vec2 currentPos = this.getPCore().getPosition();
        double desiredAngle = targetPos.sub(currentPos).toRadians();

        double angleDiff = desiredAngle - currentAngle;

        while (angleDiff <= -Math.PI) {
            angleDiff += 2 * Math.PI;
        }
        while (angleDiff > Math.PI) {
            angleDiff -= 2 * Math.PI;
        }
        if (Math.abs(angleDiff) > ROTATIAN_SPEED) {
            angleDiff = Math.signum(angleDiff) * ROTATIAN_SPEED;
        }

        double newAngle = currentAngle + angleDiff;
        double currentSpeed = currentVelocity.norm();

        Vec2 newVelocity = new Vec2(Math.cos(newAngle), Math.sin(newAngle)).mul(currentSpeed);

        this.getPCore().setVelocity(newVelocity);

        this.getPCore().addVelocity(new Vec2(Math.cos(newAngle), Math.sin(newAngle)).mul(SPEED));
        this.getPCore().applyDrag(0.95);
    }
}
