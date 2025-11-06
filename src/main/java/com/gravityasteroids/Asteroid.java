package com.gravityasteroids;

import java.awt.Graphics2D;
import java.awt.Color;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Asteroid {
    public Vector2D position;
    public Vector2D velocity;
    public Vector2D acceleration = new Vector2D(0, 0);
    public Vector2D size = new Vector2D(30, 30);
    public int mass;

    public Asteroid(Vector2D initPosition, Vector2D initVelocity, int mass) {
        this.position = initPosition;
        this.velocity = initVelocity;
        this.mass = mass;
    }

    public void move(int sWidth, int sHeight, Asteroid target) {
        this.velocity = this.velocity.add(this.acceleration);
        // if (target.position.subtract(this.position).getNorm() >= this.size.add(target.size).scalarMultiply(0.5).getNorm()) {
            this.position = new Vector2D(this.position.getX() + this.velocity.getX(), this.position.getY() + this.velocity.getY());
        // }

        // bounce off of walls
        // if (this.position.getX() <= 0) {
        //     this.velocity = new Vector2D(-this.velocity.getX(), this.velocity.getY());
        //     this.acceleration = new Vector2D(-this.acceleration.getX(), this.acceleration.getY());
        //     this.position = new Vector2D(10, this.position.getY());
        // } else if (this.position.getX() + this.size.getX() >= sWidth) {
        //     this.velocity = new Vector2D(-this.velocity.getX(), this.velocity.getY());
        //     this.acceleration = new Vector2D(-this.acceleration.getX(), this.acceleration.getY());
        //     this.position = new Vector2D(this.position.getX() - 10, this.position.getY());
        // }
        // if (this.position.getY() <= 0) {
        //     this.velocity = new Vector2D(this.velocity.getX(), -this.velocity.getY());
        //     this.acceleration = new Vector2D(this.acceleration.getX(), -this.acceleration.getY());
        //     this.position = new Vector2D(this.position.getX(), 10);
        // } else if (this.position.getY() + this.size.getY() >= sHeight) {
        //     this.velocity = new Vector2D(this.velocity.getX(), -this.velocity.getY());
        //     this.acceleration = new Vector2D(this.acceleration.getX(), -this.acceleration.getY());
        //     this.position = new Vector2D(this.position.getX(), this.position.getY() - 10);
        // }

        // wrap-around
        // if (this.position.getX() <= -this.size.getX()) {
        //     this.position = new Vector2D(sWidth + this.size.getX(), this.position.getY());
        // } else if (this.position.getX() + this.size.getX() >= sWidth + this.size.getX() * 2) {
        //     this.position = new Vector2D(-this.size.getX(), this.position.getY());
        // }
        // if (this.position.getY() <= -this.size.getY()) {
        //     this.position = new Vector2D(this.position.getX(), sHeight + this.size.getY());
        // } else if (this.position.getY() + this.size.getY() >= sHeight + this.size.getY() * 2) {
        //     this.position = new Vector2D(-this.position.getX(), this.size.getY());
        // }

        System.out.printf("pos: %f, %f vel: %f, %f\n", this.position.getX(), this.position.getY(), this.velocity.getX(), this.velocity.getY());
    }

    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.CYAN);
        g2d.fillOval((int) this.position.getX(), (int) this.position.getY(), (int) this.size.getX(), (int) this.size.getY());
    }

    public void applyGForceFrom(Asteroid target) {
        Vector2D distanceVec = target.position.subtract(this.position);

        double distance = distanceVec.getNorm();
        double distanceSquared = distance * distance;

        if (distanceSquared < 30) {
            distanceSquared = 30;
        }

        final double G_CONSTANT = 6.6;
        double forceMagnitude = (G_CONSTANT * this.mass * target.mass) / distanceSquared;

        double accelerationMagnitude = forceMagnitude / this.mass;

        Vector2D direction = distanceVec.normalize();

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMagnitude);

        this.acceleration = this.acceleration.add(accelerationVec);
    }
}
