package gravitoids.entity.ship.module.weapon.projectile;

import java.awt.Graphics2D;
import java.util.ArrayList;

import gravitoids.core.Game;
import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class Missile extends Projectile {
    private static final Img IMG = new Img("/resources/sprites/projectile/bullet.png");

    private static final double SPEED = 0.5;
    private static final double ROTATIAN_SPEED = Math.PI / 72;

    private final double damageMultiplyer;

    private double rotation;
    private double health;

    private Entity targetEntity;

    public Missile(Vec2 position, Vec2 velocity, Vec2 size, double mass, double health, double damageMultiplyer,
            double gravityMultiplyer) {
        super(createPCore(position, velocity, size, mass));
        IMG.rescale(size);
        this.health = health;
        this.damageMultiplyer = damageMultiplyer;
        this.getPCore().setGravityMultiplier(gravityMultiplyer);
        this.setClosestEntity(Game.getShip(), Game.getEntities());
    }

    private static PCore createPCore(Vec2 position, Vec2 velocity, Vec2 size, double mass) {
        return new PCore(position, velocity, size, mass);
    }

    private void setClosestEntity(Entity sourceEntity, ArrayList<Entity> entities) {
        double minDistance = Double.MAX_VALUE;
        Entity closestEntity = null;
        for (int i = 1; i < entities.size(); ++i) {
            Entity e = entities.get(i);
            if (e == null) {
                continue;
            }
            if (e instanceof Projectile) {
                continue;
            }
            double distance = e.getPCore().getPosition().sub(sourceEntity.getPCore().getPosition()).norm();
            if (distance < minDistance) {
                minDistance = distance;
                closestEntity = e;
            }
            System.out.printf("minDistance: %f\n", minDistance);
        }
        this.targetEntity = closestEntity;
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

private void trackTarget() {
    // 1. Target Validation
    if (this.targetEntity instanceof Damageable damageableTargetEntity) {
        if (!damageableTargetEntity.isAlive()) {
            this.targetEntity = null;
        }
    }
    if (this.targetEntity == null) {
        return;
    }

    // 2. Calculate Current and Desired Angles
    Vec2 currentVelocity = this.getPCore().getVelocity();
    double currentAngle = currentVelocity.toRadians();
    
    Vec2 targetPos = this.targetEntity.getPCore().getPosition();
    Vec2 currentPos = this.getPCore().getPosition();
    double desiredAngle = targetPos.sub(currentPos).toRadians();

    // 3. Find the shortest way to turn (Angular Difference)
    double angleDiff = desiredAngle - currentAngle;

    // Normalize angle difference to (-PI, PI] to handle the wrap-around
    while (angleDiff <= -Math.PI) angleDiff += 2 * Math.PI;
    while (angleDiff > Math.PI) angleDiff -= 2 * Math.PI;

    // 4. Clamp the turn to ROTATIAN_SPEED
    if (Math.abs(angleDiff) > ROTATIAN_SPEED) {
        angleDiff = Math.signum(angleDiff) * ROTATIAN_SPEED;
    }

    // 5. Apply the new direction
    double newAngle = currentAngle + angleDiff;
    double currentSpeed = currentVelocity.norm();
    
    // Maintain current speed but update direction
    Vec2 newVelocity = new Vec2(Math.cos(newAngle), Math.sin(newAngle)).mul(currentSpeed);
    
    this.getPCore().setVelocity(newVelocity);
    
    // 6. Thrust forward (optional, if you want it to accelerate)
    this.getPCore().addVelocity(new Vec2(Math.cos(newAngle), Math.sin(newAngle)).mul(SPEED));
    this.getPCore().applyDrag(0.95);
}

    private void rotateSprite() {
        Vec2 velocity = this.getPCore().getVelocity();
        if (velocity.norm() == 0) {
            return;
        }

        this.rotation = velocity.toRadians();
    }

    @Override
    public void takeDamage(double value) {
        this.health -= value;
    }

    @Override
    public boolean isAlive() {
        return this.health > 0;
    }
}
