package com.gravitoids;

import java.util.List;
import java.util.Random;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class AsteroidSpawner {
    private List<Asteroid> asteroidList;
    private long delay;
    private double delayAcceleration;
    private int spawnDistance;
    private double initialVelocityMultiplier;

    private long lastSpawnTime = 0;

    private Random r = new Random();

    public AsteroidSpawner(List<Asteroid> asteroidList, long delay, double delayAcceleration, int spawnDistance, double initialVelocityMultiplier) {
        this.asteroidList = asteroidList;
        this.delay = delay;
        this.delayAcceleration = delayAcceleration;
        this.spawnDistance = spawnDistance;
        this.initialVelocityMultiplier = initialVelocityMultiplier;
    }

    public void spawn(long tickStartTime) {
        if (this.lastSpawnTime + this.delay >= tickStartTime) {
            return;
        }
        this.delay *= this.delayAcceleration;
        this.lastSpawnTime = tickStartTime;

        double angle = this.r.nextDouble(2 * Math.PI);

        double cosAngle = Math.cos(angle);
        double sinAngle = Math.sin(angle);

        Vector2D direction = new Vector2D(
            sinAngle,
            (-1) * cosAngle
        );

        Vector2D velocity = direction.scalarMultiply((-1) * this.initialVelocityMultiplier);
        Vector2D position = direction.scalarMultiply(this.spawnDistance).add(new Vector2D(400, 400)); // NOTE: temporary adding 400 to offset to the center, needs to use actual screen size

        int asteroidType = this.r.nextInt(10);
        if (asteroidType == 0) {
            this.asteroidList.add(new Asteroid(new PCore(ObjectType.ASTEROID, position, velocity, 500, 24, 0.5, true, PCoreSimulationStates.FULL, 2, 2)));
        } else {
            this.asteroidList.add(new Asteroid(new PCore(ObjectType.ASTEROID, position, velocity, 200, 12, 0.5, true, PCoreSimulationStates.FULL, 1, 1)));
        }
    }
}
