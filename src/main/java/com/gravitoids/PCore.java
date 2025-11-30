package com.gravitoids;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class PCore {
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration = new Vector2D(0,0);
    private boolean simulate;
    private double gravityResistance;
    private final double mass;
    private final double radius;
    private static final double G_CONSTANT = 6.6;

    public PCore(Vector2D position, Vector2D velocity, double mass, double radius, double gravityResistance, boolean simulate) {
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
        this.gravityResistance = gravityResistance;
        this.simulate = simulate;
    }

    public Vector2D getPosition() {
        return this.position;
    }

    public void setPosition(Vector2D position) {
        this.position = position;
    }

    public Vector2D getVelocity() {
        return this.velocity;
    }

    public void setVelocity(Vector2D velocity) {
        this.velocity = velocity;
    }

    public double getMass() {
        return this.mass;
    }

    public double getRadius() {
        return this.radius;
    }

    public boolean isSimulated() {
        return this.simulate;
    }

    public void move() {
        if (!this.simulate) {
            return;
        }

        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vector2D(0,0);
        this.position = this.position.add(this.velocity);
    }

    public void applyDrag(final double dragMag) {
        if (!this.simulate) {
            return;
        }

        if (this.velocity.getNorm() < 0.1) {
            this.velocity = new Vector2D(0,0);
            return;
        }

        this.velocity = this.velocity.scalarMultiply(1 - dragMag);
    }

    public void applyGForceFrom(PCore targetPCore) {
        if (!this.simulate) {
            return;
        }

        Vector2D distanceVec = targetPCore.getPosition().subtract(this.position);

        double distance = distanceVec.getNorm();
        if (distance < 1) {
            return;
        }

        double distanceSquared = distance * distance;
        double combinedRadius = this.radius + targetPCore.getRadius();
        double combinedRadiusSquared = combinedRadius * combinedRadius;

        if (distanceSquared < combinedRadiusSquared) {
            distanceSquared = combinedRadiusSquared;
        }

        double forceMag = (this.G_CONSTANT * this.mass * targetPCore.getMass()) / distanceSquared * (1 - this.gravityResistance);

        double accelerationMag = forceMag / this.mass;

        Vector2D direction = distanceVec.normalize();

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMag);

        this.acceleration = this.acceleration.add(accelerationVec);
    }

    public void handleCollisionFrom(PCore pCore) {
        if (!this.simulate) {
            return;
        }

        Vector2D distanceVec = this.position.subtract(pCore.getPosition());
        double distance = distanceVec.getNorm();
        double combinedRadius = this.radius + pCore.getRadius();

        if (distance > combinedRadius) {
            return;
        }

        double overlap = combinedRadius - distance;
        Vector2D normalVec = distanceVec.normalize();

        double invMass1 = 1.0 / this.mass;
        double invMass2 = 1.0 / pCore.getMass();
        double invMassTotal = invMass1 + invMass2;

        Vector2D correction = normalVec.scalarMultiply(overlap);

        if (pCore.isSimulated()) {
            Vector2D correction1 = correction.scalarMultiply(invMass1 / invMassTotal);
            this.position = this.position.add(correction1);

            Vector2D correction2 = correction.scalarMultiply(invMass2 / invMassTotal);
            pCore.setPosition(pCore.getPosition().subtract(correction2));
        } else {
            this.position = this.position.add(correction);
        }


        // Recalculate distance and normal vector after position adjustment
        distanceVec = this.position.subtract(pCore.getPosition());
        normalVec = distanceVec.normalize();

        Vector2D relativeVelocity = this.velocity.subtract(pCore.getVelocity());

        // if (relativeVelocity.getNorm() > 10) {
        //     // System.out.printf("explosion\n");
        //     return;
        // }

        // System.out.printf("deflect\n");

        double speedAlongNormal = relativeVelocity.dotProduct(normalVec);

        if (speedAlongNormal >= 0) {
            return;
        }

        double restitution = 0.8;

        double impulseMag = -(1 + restitution) * speedAlongNormal / invMassTotal;

        final double IMPULSE_THRESHOLD = 0.1;
        if (impulseMag < IMPULSE_THRESHOLD) {
            return;
        }

        Vector2D impulseVec = normalVec.scalarMultiply(impulseMag);

        this.velocity = this.velocity.add(impulseVec.scalarMultiply(invMass1));
        pCore.setVelocity(pCore.getVelocity().subtract(impulseVec.scalarMultiply(invMass2)));
    }
}
