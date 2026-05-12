package gravitoids.entity.asteroid;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;

import gravitoids.math.Vec2;
import gravitoids.core.ScreenSize;
import gravitoids.entity.Entity;

/**
 * Spawns randomized asteroids at random position at a certain distance from the screen center
 */
public class AsteroidSpawner {
    private static class AsteroidType {
        private final Function<Vec2, Asteroid> constructor;
        private final double weight;

        AsteroidType(Function<Vec2, Asteroid> constructor, double weight) {
            this.constructor = constructor;
            this.weight = weight;
        }
    }

    private final List<AsteroidType> asteroidPool = new ArrayList<>();
    private double totalWeight = 0;
    private final Random random = new Random();

    private final Consumer<Entity> entityAdder;
    private final double r = Math.max(ScreenSize.getWidth(), ScreenSize.getHeight()) / 4 * 3;
    private boolean active = false;

    private final int initialDelayMs = 2000;                                 // min/start difficulty
    private final int minDelayMs = 500;                                      // max difficulty
    private final int delayRangeMs = this.initialDelayMs - this.minDelayMs;
    private final double negativeDecayRateMs = -0.000008;                    // difficulty ramp up rate (reatches max difficulty in ~10 minutes)

    private long spawnerStartMs;
    private long lastSpawnTimeMs;

    /**
     * Creates a new AsteroidSpawner with a given method for adding new Asteroids
     */
    public AsteroidSpawner(Consumer<Entity> entityAdder) {
        this.entityAdder = entityAdder;
        this.reset();
        this.initializeAsteroidPool();
    }

    private void initializeAsteroidPool() {
        this.addAsteroidType(NormalAsteroid::new, NormalAsteroid.getSpawnWeight());
        this.addAsteroidType(ScrapAsteroid::new, ScrapAsteroid.getSpawnWeight());
    }

    private void addAsteroidType(Function<Vec2, Asteroid> constructor, double weight) {
        this.asteroidPool.add(new AsteroidType(constructor, weight));
        this.totalWeight += weight;
    }

    /**
     * Toggles spawner
     */
    public void setActive(boolean state) {
        this.active = state;
    }

    /**
     * Resets difficulty
     */
    public void reset() {
        this.spawnerStartMs = System.currentTimeMillis();
        this.lastSpawnTimeMs = this.spawnerStartMs;
        this.active = false;
    }

    /**
     * Updates the spawner, spawns asteroids if enough time has passed since last spawn
     */
    public void update() {
        if (!this.active) {
            return;
        }

        long nowMs = System.currentTimeMillis();
        long elapsedTimeMs = nowMs - this.spawnerStartMs;

        // --- this formula for exponential decay was created with the help of AI ---
        long currentSpawnDelay = (long)(this.minDelayMs + (this.delayRangeMs * Math.exp(this.negativeDecayRateMs * elapsedTimeMs)));
        // --- end ---

        if (nowMs - this.lastSpawnTimeMs < currentSpawnDelay) {
            return;
        }

        this.lastSpawnTimeMs = nowMs;
        this.spawn();
    }

    /**
     * Spawns a new randomized Asteroid
     */
    public void spawn() {
        Asteroid spawned = this.createRandomAsteroid();
        if (spawned == null) {
            return;
        }
        this.entityAdder.accept((Entity)spawned);
    }

    private Asteroid createRandomAsteroid() {
        if (this.asteroidPool.isEmpty()) {
            return null;
        }

        double roll = this.random.nextDouble() * this.totalWeight;
        double cumulativeWeight = 0;
        Vec2 spawnPos = this.generateRandomSpawnPosition();

        for (AsteroidType type : this.asteroidPool) {
            cumulativeWeight += type.weight;
            if (roll <= cumulativeWeight) {
                return type.constructor.apply(spawnPos);
            }
        }

        return this.asteroidPool.get(0).constructor.apply(spawnPos);
    }

    private Vec2 generateRandomSpawnPosition() {
        double spawnAngle = Math.random() * Math.PI * 2;
        Vec2 spawnDirection = new Vec2(Math.cos(spawnAngle), Math.sin(spawnAngle));
        return spawnDirection.mul(this.r).add(ScreenSize.getSize().div(2));
    }
}
