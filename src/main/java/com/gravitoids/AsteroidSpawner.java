package com.gravitoids;

import java.util.List;
import java.util.Random;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class AsteroidSpawner {
    private Vector2D screenSize;

    private List<Asteroid> asteroidList;
    private long delay;
    private double delayAcceleration;
    private double spawnDistance;
    private double initialVelocityMultiplier;
    private boolean isActive = false;

    private final int initialDelayMs = 2000; // min/start difficulty
    private final int minDelayMs = 200; // max difficulty
    private final int delayRangeMs = this.initialDelayMs - this.minDelayMs;
    private final double negativeDecayRateMs = -0.00002; // difficulty ramp up rate

    private long gameStartTimeMs = System.currentTimeMillis();
    private long lastSpawnTimeMs = this.gameStartTimeMs;

    private Random r = new Random();

    public AsteroidSpawner(Vector2D screenSize, List<Asteroid> asteroidList, double initialVelocityMultiplier) {
        this.screenSize = screenSize;
        this.calculateSpawnDistance();
        this.asteroidList = asteroidList;
        this.initialVelocityMultiplier = initialVelocityMultiplier;
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.spawnDistance = Math.max(this.screenSize.getX(), this.screenSize.getY()) / 2 * 1.5;
    }

    public void setActive(boolean state) {
        this.isActive = state;
    }

    public void update() {
        if (!this.isActive) {
            return;
        }

        long nowMs = System.currentTimeMillis();
        long elapsedTimeMs = nowMs - this.gameStartTimeMs;

        // NOTE: this formula for exponential decay was created with the help of AI
        long currentSpawnDelay = (long)(this.minDelayMs + (this.delayRangeMs * Math.exp(this.negativeDecayRateMs * elapsedTimeMs)));

        if (nowMs - this.lastSpawnTimeMs < currentSpawnDelay) {
            return;
        }

        System.out.printf("spawn\n");
        this.lastSpawnTimeMs = nowMs;
        this.spawn();
    }

    private void calculateSpawnDistance() {
        this.spawnDistance = Math.max(this.screenSize.getX(), this.screenSize.getY()) / 2 * 1.5;
    }

    private void spawn() {
        double angle = this.r.nextDouble(2 * Math.PI);

        Vector2D spawnDirection = new Vector2D(
            Math.sin(angle),
            (-1) * Math.cos(angle)
        );

        Vector2D velocity = spawnDirection.scalarMultiply((-1) * this.initialVelocityMultiplier);
        Vector2D position = spawnDirection.scalarMultiply(this.spawnDistance).add(new Vector2D(
            this.screenSize.getX() / 2,
            this.screenSize.getY() / 2
        ));


        int size = this.r.nextInt(15, 30);

        this.asteroidList.add(new Asteroid(new PCore(
            this.screenSize,                             // screenSize
            ObjectType.ASTEROID,                         // type
            position,                                    // position
            velocity.scalarMultiply(15 / (double)size),  // velocity
            size ^ 2,                                    // mass
            size,                                        // radius
            0.5,                                         // gravityResistance
            true,                                        // isCollision
            PCoreSimulationStates.FULL,                  // simulationState
            (size - 14) / 4,                             // health
            (size - 14) / 4                              // damage
        )));
    }
}
