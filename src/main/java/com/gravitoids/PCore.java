package com.gravitoids;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * The main physics class for handling movement, collision detection and gravitation.
 * It's used as a core for every simulated object in the game.
 */
public class PCore {
    private static final double G_CONSTANT = 6.6;
    private static final double IMPULSE_THRESHOLD = 0.1;

    private Vector2D screenSize;
    private double despawnDistance;

    private ObjectType type;
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration = new Vector2D(0, 0);
    private final double gravityResistance;
    private double mass;
    private double radius;
    private final boolean isCollision;
    private final PCoreSimulationStates simulationState;

    private int health;

    /**
     * Creates a new PCore.
     * @param screenSize        [Vector2D] Current size of the game window.
     * @param type              [ObjectType] PCore's type (i.e. Ship, Asteroid, Bullet), used for on collision interaction.
     * @param position          [Vector2D] PCore's initial position.
     * @param velocity          [Vector2D] PCore's initial velocity.
     * @param mass              [double] PCore's initial mass.
     * @param radius            [double] PCore's initial radius.
     * @param gravityResistance [double] PCore's gravity resistance.
     * @param isCollision       [boolean] Determines whether this pCore can collide with others.
     * @param simulationState   [PCoreSimulationStates] Determines how this pCore should interact with others (relating gravity, not collision).
     * @param health            [int] PCore's initial health.
     */
    public PCore(Vector2D screenSize, ObjectType type, Vector2D position, Vector2D velocity, double mass, double radius, double gravityResistance, boolean isCollision, PCoreSimulationStates simulationState, int health) {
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
    }

    /**
     * Gets the position.
     * @return [Vector2D] position.
     */
    public Vector2D getPosition() {
        return this.position;
    }

    /**
     * Gets the velocity.
     * @return [Vector2D] velocity.
     */
    public Vector2D getVelocity() {
        return this.velocity;
    }

    /**
     * Gets the radius.
     * @return [double] radius.
     */
    public double getRadius() {
        return this.radius;
    }

    /**
     * Sets the radius.
     * @param [double] radius.
     */
    public void setRadius(double radius) {
        this.radius = radius;
    }

    /**
     * Sets the mass.
     * @param [double] mass.
     */
    public void setMass(double mass) {
        this.mass = mass;
    }

    /**
     * Gets the health.
     * @return [int] health.
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Updates screenSize and recalculates it's despawnDistance.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.calculateDespawnDistance();
    }

    /**
     * Adds velocity to it's velocity.
     * @param velocity [Vector2D] Velocity to be added.
     */
    public void addVelocity(Vector2D velocity) {
        this.velocity = this.velocity.add(velocity);
    }

    /**
     * Gets whether this PCore is dead (health <= 0).
     * @return [boolean] Whether this PCore is dead.
     */
    public boolean isDead() {
        return this.health <= 0;
    }

    /**
     * Updates it's velacity based on it's acceleration and sets acceleration to (0, 0).
     */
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

    /**
     * Applyes drag by decreasing it's velocity, used for braking by the ship.
     * @param dragMag [double] Magnitude of how much velocity should be lost.
     */
    public void applyDrag(double dragMag) {
        if (this.simulationState == PCoreSimulationStates.STATIONARY) {
            return;
        }

        if (this.velocity.getNorm() < 0.1) {
            this.velocity = new Vector2D(0, 0);
            return;
        }

        this.velocity = this.velocity.scalarMultiply(1 - dragMag);
    }

    /**
     * Simulates gravity from the targetPCore onto itself.
     * AI was used in this method for the part marked by the commend.
     * Source: gemini.google.com
     * @param targetPCore [PCore] PCore used for applying gravitational force to this PCore.
     */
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

        Vector2D direction = distanceVec.normalize();

        // --- The idea of using acceleration is from AI ---
        double accelerationMag = forceMag / this.mass;

        Vector2D accelerationVec = direction.scalarMultiply(accelerationMag);

        this.acceleration = this.acceleration.add(accelerationVec);
        // --- end ---
    }

    /**
     * Handles collision detection and handling between itself and targetPCore.
     * AI was used in this method.
     * @param targetPCore [PCore] PCore against which is collision handled.
     */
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
            int tempHealth = this.health;
            boolean thisIsDead = this.takeDamage(targetPCore.health);
            boolean targetIsDead = targetPCore.takeDamage(tempHealth);
            if (thisIsDead || targetIsDead) {
                return true;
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


        distanceVec = this.position.subtract(targetPCore.position);
        normalVec = distanceVec.normalize();

        Vector2D relativeVelocity = this.velocity.subtract(targetPCore.velocity);

        // if (relativeVelocity.getNorm() > 10) {
        //     // System.out.printf("explosion\n");
        //     return true;
        // }

        // System.out.printf("deflect\n");

        double speedAlongNormal = relativeVelocity.dotProduct(normalVec);

        if (speedAlongNormal >= 0) {
            return true;
        }

        double restitution = 1.2;

        double impulseMag = -(1 + restitution) * speedAlongNormal / invMassTotal;

        if (impulseMag < IMPULSE_THRESHOLD) {
            return true;
        }

        Vector2D impulseVec = normalVec.scalarMultiply(impulseMag);

        this.velocity = this.velocity.add(impulseVec.scalarMultiply(invMass1));
        targetPCore.velocity = targetPCore.velocity.subtract(impulseVec.scalarMultiply(invMass2));

        return true;
    }

    /**
     * Calculates despawnDistance.
     */
    private void calculateDespawnDistance() {
        this.despawnDistance = Math.max(this.screenSize.getX(), this.screenSize.getY()) / 2 * 1.5;
    }

    /**
     * Applyes damage.
     * @param damage [int] Damage taken.
     * @return [boolean] Whether health <= 0.
     */
    private boolean takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            return true;
        }
        return false;
    }
}
