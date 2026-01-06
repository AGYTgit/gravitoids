package com.gravitoids;

import java.util.ArrayList;
import java.util.Random;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Spawns new asteroid outside the edges of the screen.
 */
public class AsteroidSpawner {
    private Vector2D screenSize;

    private ArrayList<Asteroid> asteroidList;
    private double delayAcceleration;
    private double spawnDistance;
    private double initialVelocityMultiplier;
    private boolean isActive = false;

    private final int initialDelayMs = 2000;                                 // min/start difficulty
    private final int minDelayMs = 200;                                      // max difficulty
    private final int delayRangeMs = this.initialDelayMs - this.minDelayMs;
    private final double negativeDecayRateMs = -0.000008;                    // difficulty ramp up rate (reatches max difficulty in ~10 minutes)

    private long gameStartTimeMs = System.currentTimeMillis();
    private long lastSpawnTimeMs = this.gameStartTimeMs;

    private Random r = new Random();

    private int[] asteroidSizesArr = {15, 25, 30};

    /**
     * Creates a new AsteroidSpawner.
     * @param screenSize                [Vector2D] Current size of the game window.
     * @param asteroidList              [ArrayList<Asteroid>] ArrayList in which all asteroids are stored.
     * @param initialVelocityMultiplier [double] Multiplier for the initial velocity of the asteroid when it spawns.
     */
    public AsteroidSpawner(Vector2D screenSize, ArrayList<Asteroid> asteroidList, double initialVelocityMultiplier) {
        this.screenSize = screenSize;
        this.calculateSpawnDistance();
        this.asteroidList = asteroidList;
        this.initialVelocityMultiplier = initialVelocityMultiplier;
    }

    /**
     * Updates screenSize and recalculates the spawnDistance.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.calculateSpawnDistance();
    }

    /**
     * Sets the isActive attribute, setting the spawning on or off.
     * @param state [boolean] New state for isActive.
     */
    public void setActive(boolean state) {
        this.isActive = state;
    }

    /**
     * Checks if it can spawn, if yes, call spawn method.
     * AI was used in this method for the part marked by the commend.
     * Source: gemini.google.com
     */
    public void update() {
        if (!this.isActive) {
            return;
        }

        long nowMs = System.currentTimeMillis();
        long elapsedTimeMs = nowMs - this.gameStartTimeMs;

        // --- this formula for exponential decay was created with the help of AI ---
        long currentSpawnDelay = (long)(this.minDelayMs + (this.delayRangeMs * Math.exp(this.negativeDecayRateMs * elapsedTimeMs)));
        // --- end ---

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


        int index = this.r.nextInt(3);
        int size = this.asteroidSizesArr[index];

        this.asteroidList.add(new Asteroid(
            new PCore(
                this.screenSize,                             // screenSize
                ObjectType.ASTEROID,                         // type
                position,                                    // position
                velocity.scalarMultiply(15 / (double)size),  // velocity
                size ^ 2,                                    // mass
                size,                                        // radius
                0.5,                                         // gravityResistance
                true,                                        // isCollision
                PCoreSimulationStates.FULL,                  // simulationState
                index + 1                                    // health
            ),
            this.asteroidSizesArr                            // asteroidSizesArr
        ));
    }
}
