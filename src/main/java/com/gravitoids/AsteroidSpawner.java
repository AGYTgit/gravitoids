package com.gravitoids;

import java.util.List;
import java.util.Random;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class AsteroidSpawner {
    private final Vector2D screenSize;

    private List<Asteroid> asteroidList;
    private long delay;
    private double delayAcceleration;
    private double spawnDistance;
    private double initialVelocityMultiplier;
    private boolean isActive = false;

    private long lastSpawnTime = 0;

    private Random r = new Random();

    public AsteroidSpawner(Vector2D screenSize, List<Asteroid> asteroidList, long delay, double delayAcceleration, double initialVelocityMultiplier) {
        this.screenSize = screenSize;
        this.spawnDistance = Math.max(this.screenSize.getX(), this.screenSize.getY())/2*1.5;
        this.asteroidList = asteroidList;
        this.delay = delay;
        this.delayAcceleration = delayAcceleration;
        this.initialVelocityMultiplier = initialVelocityMultiplier;
    }

    public void setActive(boolean state) {
        this.isActive = state;
    }

    public void spawn(long tickStartTime) {
        if (!isActive) {
            return;
        }

        if (this.lastSpawnTime + this.delay >= tickStartTime) {
            return;
        }
        this.delay *= this.delayAcceleration;
        this.lastSpawnTime = tickStartTime;

        double angle = this.r.nextDouble(2 * Math.PI);

        Vector2D direction = new Vector2D(
            Math.sin(angle),
            (-1) * Math.cos(angle)
        );

        Vector2D velocity = direction.scalarMultiply((-1) * this.initialVelocityMultiplier);
        Vector2D position = direction.scalarMultiply(this.spawnDistance).add(new Vector2D(
            this.screenSize.getX() / 2,
            this.screenSize.getY() / 2
        )); // BUG:

        int asteroidType = this.r.nextInt(10);
        synchronized (this.asteroidList) {
            if (asteroidType == 0) {
                this.asteroidList.add(new Asteroid(new PCore(
                    this.screenSize,
                    ObjectType.ASTEROID,
                    position,
                    velocity,
                    500,
                    24,
                    0.5,
                    true,
                    PCoreSimulationStates.FULL,
                    2,
                    2
                )));
            } else {
                this.asteroidList.add(new Asteroid(new PCore(
                    this.screenSize,
                    ObjectType.ASTEROID,
                    position,
                    velocity,
                    200,
                    12,
                    0.5,
                    true,
                    PCoreSimulationStates.FULL,
                    1,
                    1
                )));
            }
        }
    }
}
