package com.gravitoids;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class PCore {
    private static final double G_CONSTANT = 6.6;

    private Vector2D screenSize;
    private double despawnDistance;

    private ObjectType type;
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration = new Vector2D(0, 0);
    private final double gravityResistance;
    private final double mass;
    private final double radius;
    private final boolean isCollision;
    private final PCoreSimulationStates simulationState;

    private int health;
    private int damage;

    public PCore(Vector2D screenSize, ObjectType type, Vector2D position, Vector2D velocity, double mass, double radius, double gravityResistance, boolean isCollision, PCoreSimulationStates simulationState, int health, int damage) {
        this.screenSize = screenSize;
        this.calculateDespawnDistance();

        this.type = type;

        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
        this.gravityResistance = gravityResistance;
        this.isCollision = isCollision;
        this.simulationState = simulationState;

        this.health = health;
        this.damage = damage;
    }

    private void calculateDespawnDistance() {
        this.despawnDistance = Math.max(this.screenSize.getX(), this.screenSize.getY())/2*1.5;
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.calculateDespawnDistance();
    }

    public Vector2D getPosition() {
        return this.position;
    }

    public Vector2D getVelocity() {
        return this.velocity;
    }

    public void addVelocity(Vector2D velocity) {
        this.velocity = this.velocity.add(velocity);
    }

    public double getRadius() {
        return this.radius;
    }

    public boolean takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            return true;
        }
        return false;
    }

    public boolean isDead() {
        return this.health <= 0;
    }

    public void move() {
        if (this.simulationState == PCoreSimulationStates.STATIONARY) {
            return;
        }

        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vector2D(0, 0);
        this.position = this.position.add(this.velocity);

        if (this.position.subtract(this.screenSize.scalarMultiply(0.5)).getNorm() >= this.despawnDistance) {
            this.health = 0;
        }
    }

    public void applyDrag(final double dragMag) {
        if (this.simulationState == PCoreSimulationStates.STATIONARY) {
            return;
        }

        if (this.velocity.getNorm() < 0.1) {
            this.velocity = new Vector2D(0, 0);
            return;
        }

        this.velocity = this.velocity.scalarMultiply(1 - dragMag);
    }

    public void applyGForceFrom(PCore targetPCore) {
        if (this.simulationState == PCoreSimulationStates.PULL_ONLY) {
            return;
        }

        Vector2D distanceVec = targetPCore.position.subtract(this.position);

        double distance = distanceVec.getNorm();
        if (distance < 1) {
            return;
        }

        double distanceSquared = distance * distance;
        double combinedRadius = this.radius + targetPCore.radius;
        double combinedRadiusSquared = combinedRadius * combinedRadius;

        if (distanceSquared < combinedRadiusSquared) {
            distanceSquared = combinedRadiusSquared;
        }

        double forceMag = (this.G_CONSTANT * this.mass * targetPCore.mass) / distanceSquared * (1 - this.gravityResistance);

        double accelerationMag = forceMag / this.mass;

        Vector2D direction = distanceVec.normalize();

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMag);

        this.acceleration = this.acceleration.add(accelerationVec);
    }

    public boolean handleCollisionFrom(PCore targetPCore) {
        if (!this.isCollision) {
            return false;
        }

        Vector2D distanceVec = this.position.subtract(targetPCore.position);
        double distance = distanceVec.getNorm();
        double combinedRadius = this.radius + targetPCore.radius;

        if (distance > combinedRadius) {
            return false;
        }

        if (distance < 1) {
            distance = 1;
        }

        if (this.type != ObjectType.ASTEROID || targetPCore.type != ObjectType.ASTEROID) {
            // deal damage
            boolean thisIsDead = this.takeDamage(targetPCore.damage);
            boolean targetIsDead = targetPCore.takeDamage(this.damage);
            if (thisIsDead || targetIsDead) {
                return true; // NOTE: maybe add bounce after destruction
            }
        }

        double overlap = combinedRadius - distance;
        Vector2D normalVec = distanceVec.normalize();

        double invMass1 = 1.0 / this.mass;
        double invMass2 = 1.0 / targetPCore.mass;
        double invMassTotal = invMass1 + invMass2;

        Vector2D correction = normalVec.scalarMultiply(overlap);

        if (targetPCore.simulationState != PCoreSimulationStates.STATIONARY) {
            Vector2D correction1 = correction.scalarMultiply(invMass1 / invMassTotal);
            this.position = this.position.add(correction1);

            Vector2D correction2 = correction.scalarMultiply(invMass2 / invMassTotal);
            targetPCore.position = targetPCore.position.subtract(correction2);
        } else {
            this.position = this.position.add(correction);
        }


        // Recalculate distance and normal vector after position adjustment
        distanceVec = this.position.subtract(targetPCore.position);
        normalVec = distanceVec.normalize();

        Vector2D relativeVelocity = this.velocity.subtract(targetPCore.velocity);

        // if (relativeVelocity.getNorm() > 10) {
        //     // System.out.printf("explosion\n");
        //     return true;
        // }

        // return false;

        // System.out.printf("deflect\n");

        double speedAlongNormal = relativeVelocity.dotProduct(normalVec);

        if (speedAlongNormal >= 0) {
            return true;
        }

        double restitution = 1.2;

        double impulseMag = -(1 + restitution) * speedAlongNormal / invMassTotal;

        final double IMPULSE_THRESHOLD = 0.1;
        if (impulseMag < IMPULSE_THRESHOLD) {
            return true;
        }

        Vector2D impulseVec = normalVec.scalarMultiply(impulseMag);

        this.velocity = this.velocity.add(impulseVec.scalarMultiply(invMass1));
        targetPCore.velocity = targetPCore.velocity.subtract(impulseVec.scalarMultiply(invMass2));

        return true;
    }
}
