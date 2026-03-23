package gravitoids.entity.physics;

import java.util.ArrayList;

import gravitoids.entity.Entity;

import gravitoids.math.Vec2;

public class PCore {
    private static final double G_CONSTANT = 6.6;
    private static final double IMPULSE_THRESHOLD = 0.1;

    private CCore cCore;

    private Vec2 position;
    private Vec2 velocity;
    private Vec2 acceleration;
    private Vec2 size;
    private double mass;

    public PCore(Vec2 position, Vec2 size, double mass, CCore cCore) {
        this.position = position;
        this.size = size;
        this.mass = mass;
        this.velocity = new Vec2();
        this.acceleration = new Vec2();
        this.cCore = cCore;
    }

    public PCore(Vec2 position, Vec2 size, double mass) {
        this.position = position;
        this.size = size;
        this.mass = mass;
        this.velocity = new Vec2();
        this.acceleration = new Vec2();
        this.cCore = null;
    }

    public CCore getCCore() {
        return this.cCore;
    }

    public Vec2 getPosition() {
        return this.position;
    }

    public Vec2 getVelocity() {
        return this.velocity;
    }

    public Vec2 getSize() {
        return this.size;
    }

    public void addVelocity(Vec2 velocity) {
        this.velocity = this.velocity.add(velocity);
    }

    public void addAcceleration(Vec2 acceleration) {
        this.acceleration = this.acceleration.add(acceleration);
    }

    public void applyDrag(float magnitude) {
        if (magnitude < 0 || magnitude > 1) {
            throw new IllegalArgumentException("Magnitude must be between 0 and 1, got: " + magnitude);
        }
        this.velocity = this.velocity.mul(magnitude);
    }

    public void update() {
        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vec2();
        this.position = this.position.add(this.velocity).mod(800); // TODO: use screen size
    }

    public void applyEnergyInDirection(Vec2 direction, double energy) {
        this.addAcceleration(direction.mul(energy).div(this.mass));
    }

    public void applyGravity(ArrayList<Entity> entities) {
        for (int i = 0; i < entities.size(); ++i) {
            Entity targetEntity = entities.get(i);
            if (targetEntity == null) {
                continue;
            }
            PCore targetPCore = targetEntity.getPCore();
            if (targetPCore == this) {
                continue;
            }

            this.applyPullForce(targetPCore);
            // Vec2 direction = targetPCore.getPosition().sub(this.position).normalize();
            // this.addAcceleration(direction);
        }
    }

    private void applyPullForce(PCore targetPCore) {
        Vec2 distanceVec = targetPCore.position.sub(this.position);

        double distance = distanceVec.norm();
        if (distance < 1) {
            return;
        }

        double radius = (this.size.getX() + this.size.getY()) / 2;
        double targetRadius = (targetPCore.size.getX() + targetPCore.size.getY()) / 2;
        double distanceSquared = distance * distance;
        double combinedRadius = radius + targetRadius;
        double combinedRadiusSquared = combinedRadius * combinedRadius;

        if (distanceSquared < combinedRadiusSquared) {
            distanceSquared = combinedRadiusSquared;
        }

        // double forceMag = (G_CONSTANT * this.mass * targetPCore.mass) / distanceSquared * (1 - this.gravityResistance);
        double forceMag = (G_CONSTANT * this.mass * targetPCore.mass) / distanceSquared;

        Vec2 direction = distanceVec.normalize();

        double accelerationMag = forceMag / this.mass;

        Vec2 accelerationVec = direction.mul(accelerationMag);

        this.acceleration = this.acceleration.add(accelerationVec);
    }

    public void handleCollision(PCore targetPCore) {
        Vec2 distanceVec = this.position.sub(targetPCore.position);
        double distance = distanceVec.norm();
        double radius = (this.size.getX() + this.size.getY()) / 2;
        double targetRadius = (targetPCore.size.getX() + targetPCore.size.getY()) / 2;
        double combinedRadius = radius + targetRadius;

        if (distance > combinedRadius) {
            return;
        }

        if (distance < 1) {
            distance = 1;
        }

        double overlap = combinedRadius - distance;
        Vec2 normalVec = distanceVec.normalize();

        double invMass1 = 1.0 / this.mass;
        double invMass2 = 1.0 / targetPCore.mass;
        double invMassTotal = invMass1 + invMass2;

        Vec2 correction = normalVec.mul(overlap);

        Vec2 correction1 = correction.mul(invMass1 / invMassTotal);
        this.position = this.position.add(correction1);

        Vec2 correction2 = correction.mul(invMass2 / invMassTotal);
        targetPCore.position = targetPCore.position.sub(correction2);


        distanceVec = this.position.sub(targetPCore.position);
        normalVec = distanceVec.normalize();

        Vec2 relativeVelocity = this.velocity.sub(targetPCore.velocity);

        double speedAlongNormal = relativeVelocity.dot(normalVec);

        if (speedAlongNormal >= 0) {
            return;
        }

        double restitution = 1.2;

        double impulseMag = -(1 + restitution) * speedAlongNormal / invMassTotal;

        if (impulseMag < IMPULSE_THRESHOLD) {
            return;
        }

        Vec2 impulseVec = normalVec.mul(impulseMag);

        this.velocity = this.velocity.add(impulseVec.mul(invMass1));
        targetPCore.velocity = targetPCore.velocity.sub(impulseVec.mul(invMass2));

        return;
    }
}
