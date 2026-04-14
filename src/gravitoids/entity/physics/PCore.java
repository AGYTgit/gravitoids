package gravitoids.entity.physics;

import java.util.ArrayList;

import gravitoids.core.ScreenSize;
import gravitoids.entity.Entity;

import gravitoids.math.Vec2;

public class PCore {
    private static final double G_CONSTANT = 6.6;

    private double gravityMultiplier = 1;

    private Vec2 position;
    private Vec2 velocity;
    private Vec2 acceleration;
    private Vec2 size;
    private double mass;

    public PCore(Vec2 position, Vec2 size, double mass) {
        this.position = position;
        this.size = size;
        this.mass = mass;
        this.velocity = new Vec2();
        this.acceleration = new Vec2();
    }

    public PCore(Vec2 position, Vec2 velocity, Vec2 size, double mass) {
        this.position = position;
        this.velocity = velocity;
        this.size = size;
        this.mass = mass;
        this.acceleration = new Vec2();
    }

    public Vec2 getPosition() {
        return this.position;
    }

    public void setPosition(Vec2 position) {
        this.position = position;
    }

    public Vec2 getVelocity() {
        return this.velocity;
    }

    public void setVelocity(Vec2 velocity) {
        this.velocity = velocity;
    }

    public Vec2 getSize() {
        return this.size;
    }

    public double getMass() {
        return this.mass;
    }

    public void addVelocity(Vec2 velocity) {
        this.velocity = this.velocity.add(velocity);
    }

    public void addAcceleration(Vec2 acceleration) {
        this.acceleration = this.acceleration.add(acceleration);
    }

    public void setGravityMultiplier(double gravityMultiplier) {
        this.gravityMultiplier = gravityMultiplier;
    }

    public void applyDrag(double magnitude) {
        if (magnitude < 0 || magnitude > 1) {
            throw new IllegalArgumentException("Magnitude must be between 0 and 1, got: " + magnitude);
        }
        this.velocity = this.velocity.mul(magnitude);
    }

    public void update() {
        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vec2();
        this.position = this.position
            .add(this.velocity)
            .modX(ScreenSize.getWidth())
            .modY(ScreenSize.getHeight());
    }

    public void applyEnergyInDirection(Vec2 direction, double energy) {
        this.addAcceleration(direction.mul(energy).div(this.mass));
    }

    public static void applyGravityBetweenMultiple(ArrayList<Entity> entities) {
        for (int i = 0; i < entities.size(); ++i) {
            Entity sourceEntity = entities.get(i);
            if (sourceEntity == null) {
                continue;
            }
            for (int j = i + 1; j < entities.size(); ++j) {
                Entity targetEntity = entities.get(j);
                if (targetEntity == null) {
                    continue;
                }

                applyPullForceBetween(sourceEntity, targetEntity);
            }
        }
    }

    private static void applyPullForceBetween(Entity sourceEntity, Entity targetEntity) {
        PCore sourcePCore = sourceEntity.getPCore();
        PCore targetPCore = targetEntity.getPCore();

        Vec2 distanceVec = targetPCore.position.sub(sourcePCore.position);

        double distance = distanceVec.norm();
        if (distance < 1) {
            return;
        }

        double radius = (sourcePCore.size.getX() + sourcePCore.size.getY()) / 2;
        double targetRadius = (targetPCore.size.getX() + targetPCore.size.getY()) / 2;
        double distanceSquared = distance * distance;
        double combinedRadius = radius + targetRadius;
        double combinedRadiusSquared = combinedRadius * combinedRadius;

        if (distanceSquared < combinedRadiusSquared) {
            distanceSquared = combinedRadiusSquared;
        }

        double forceMag = (G_CONSTANT * sourcePCore.mass * targetPCore.mass) / distanceSquared;

        Vec2 direction = distanceVec.normalize();

        Vec2 sourceAccelerationVec = direction.mul(sourceEntity.getPCore().gravityMultiplier).mul(forceMag / sourcePCore.mass);
        Vec2 targetAccelerationVec = direction.mul(targetEntity.getPCore().gravityMultiplier).mul(forceMag / targetPCore.mass).mul(-1);

        sourcePCore.acceleration = sourcePCore.acceleration.add(sourceAccelerationVec);
        targetPCore.acceleration = targetPCore.acceleration.add(targetAccelerationVec);

    }
}
