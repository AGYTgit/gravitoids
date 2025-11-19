package com.gravitoids;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class GCore {
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration;
    private boolean simulate;
    private final double mass;
    private final double radius;
    private final double G_CONSTANT = 6.6;

    public GCore(Vector2D position, Vector2D velocity, Vector2D acceleration, double mass, double radius, boolean simulate) {
        this.position = position;
        this.velocity = velocity;
        this.acceleration = acceleration;
        this.mass = mass;
        this.radius = radius;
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

    public void move() {
        if (!this.simulate) {
            return;
        }

        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vector2D(0,0);
        this.position = this.position.add(this.velocity);
        // System.out.printf("%f %f %f %f\n", this.position.getX(), this.position.getY(), this.velocity.getX(), this.velocity.getY());
    }

    public void applyGForceFrom(GCore targetGCore) {
        if (!this.simulate) {
            return;
        }

        Vector2D distanceVec = targetGCore.getPosition().subtract(this.position);

        double distance = distanceVec.getNorm();
        if (distance == 0) {
            return;
        }

        double distanceSquared = distance * distance;
        double combinedRadius = this.radius + targetGCore.getRadius();
        if (distanceSquared < combinedRadius) {
            distanceSquared = combinedRadius;
        }

        double forceMagnitude = (this.G_CONSTANT * this.mass * targetGCore.getMass()) / distanceSquared;

        double accelerationMagnitude = forceMagnitude / this.mass;

        Vector2D direction = distanceVec.normalize();

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMagnitude);

        this.acceleration = this.acceleration.add(accelerationVec);
    }

    public void handleCollisionFrom(GCore gCore) {
        if (this.position.distance(gCore.getPosition()) >= (this.radius + gCore.getRadius()) / 2) {
            return;
        }

        if (this.velocity.distance(gCore.getVelocity()) > 10) {
            System.out.printf("explosion\n");
            return;
        }

        System.out.printf("deflect\n");


        Vector2D distanceVec = this.position.subtract(gCore.getPosition());
        Vector2D normalVector = distanceVec.normalize();

        Vector2D relativeVelocity = this.velocity.subtract(gCore.getVelocity());

        if (relativeVelocity.getX() + relativeVelocity.getY() > 1) {
            relativeVelocity = new Vector2D(0,0);
        }

        double speedAlongNormal = relativeVelocity.dotProduct(normalVector);

        if (speedAlongNormal > 0) {
            return;
        }

        double restitution = 1.0;
        double massTerm = 1.0 / this.mass + 1.0 / gCore.getMass();
        double impulseMagnitude = -(1 + restitution) * speedAlongNormal / massTerm;

        Vector2D impulseVector = normalVector.scalarMultiply(impulseMagnitude);

        this.velocity = this.velocity.add(impulseVector.scalarMultiply(1.0 / this.mass));
        gCore.setVelocity(gCore.getVelocity().subtract(impulseVector.scalarMultiply(1.0 / gCore.getMass())));

    }
}
