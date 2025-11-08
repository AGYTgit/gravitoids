package com.gravitoids;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class GCore {
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration;
    private double mass;
    private boolean simulate;
    private double radius = 30;

    public GCore(Vector2D position, Vector2D velocity, Vector2D acceleration, double mass, boolean simulate) {
        this.position = position;
        this.velocity = velocity;
        this.acceleration = acceleration;
        this.mass = mass;
        this.simulate = simulate;
    }

    public Vector2D getPosition() {
        return this.position;
    }

    public void setPosition(Vector2D position) {
        this.position = position;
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
        this.position = this.position.add(this.velocity);
        System.out.printf("%f %f %f %f\n", this.position.getX(), this.position.getY(), this.velocity.getX(), this.velocity.getY());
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
        if (distanceSquared < 32) {
            distanceSquared = 32;
        }

        final double G_CONSTANT = 6.6;
        double forceMagnitude = (G_CONSTANT * this.mass * targetGCore.getMass()) / distanceSquared;

        double accelerationMagnitude = forceMagnitude / this.mass;

        Vector2D direction = distanceVec.normalize();

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMagnitude);

        this.acceleration = this.acceleration.add(accelerationVec);
    }

    public void handleCollisionFrom(GCore gCore) {
        Vector2D distanceVec = gCore.getPosition().subtract(this.position);
        if (distanceVec.getNorm() < (this.radius + gCore.getRadius()) / 2) {
            this.position = this.position.add(distanceVec.scalarMultiply(0.5));
            gCore.setPosition(this.position.add(distanceVec.scalarMultiply(-0.5)));
        }
    }
}
