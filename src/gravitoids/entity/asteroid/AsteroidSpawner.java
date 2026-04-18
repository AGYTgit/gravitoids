package gravitoids.entity.asteroid;

import java.util.function.Consumer;

import gravitoids.math.Vec2;
import gravitoids.core.ScreenSize;
import gravitoids.entity.Entity;

public class AsteroidSpawner {
    private final Consumer<Entity> entityAdder;

    private final double r = Math.max(ScreenSize.getWidth(), ScreenSize.getHeight()) / 4 * 3;

    private boolean active = false;

    private final int initialDelayMs = 2000;                                 // min/start difficulty
    private final int minDelayMs = 200;                                      // max difficulty
    private final int delayRangeMs = this.initialDelayMs - this.minDelayMs;
    private final double negativeDecayRateMs = -0.000008;                    // difficulty ramp up rate (reatches max difficulty in ~10 minutes)

    private long spawnerStartMs;
    private long lastSpawnTimeMs;


    public AsteroidSpawner(Consumer<Entity> entityAdder) {
        this.entityAdder = entityAdder;
        this.resetDifficulty();
    }

    public void setActive(boolean state) {
        this.active = state;
    }

    public void resetDifficulty() {
        this.spawnerStartMs = System.currentTimeMillis();
        this.lastSpawnTimeMs = this.spawnerStartMs;
        this.active = false;
    }

    public void spawn() {
        this.entityAdder.accept((Entity) this.createAsteroid());
    }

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

        System.out.printf("spawn\n");
        this.lastSpawnTimeMs = nowMs;
        this.spawn();
    }

    private Asteroid createAsteroid() {
        Vec2 position = this.generateRandomSpawnPosition();
        // Vec2 wrappedPosition = position.modX(ScreenSize.getWidth()).modY(ScreenSize.getHeight());
        Vec2 wrappedPosition = position;
        System.out.printf("pos: %s, %s\n", wrappedPosition.getX(), wrappedPosition.getY());
        Vec2 velocity = this.generateRandomVelocityInDirection(
                wrappedPosition,
                ScreenSize.getSize().div(2));
        double mass = 10;

        return new NormalAsteroid(
                wrappedPosition,
                velocity,
                mass);
    }

    private Vec2 generateRandomSpawnPosition() {
        double spawnAngle = Math.random() * Math.PI * 2;
        Vec2 spawnDirection = new Vec2(
                Math.cos(spawnAngle),
                Math.sin(spawnAngle));
        Vec2 spawnPosition = spawnDirection.mul(this.r);
        return spawnPosition.add(ScreenSize.getSize().div(2));
    }

    private Vec2 generateRandomVelocityInDirection(Vec2 source, Vec2 target) {
        Vec2 direction = target.sub(source).normalize();
        double angle = direction.toRadians();

        double spread = Math.toRadians(10);
        double randomAngleOffset = (Math.random() * 2 - 1) * spread;

        double randomizedAngle = angle + randomAngleOffset;
        double speed = 3;

        return new Vec2(
                Math.cos(randomizedAngle),
                Math.sin(randomizedAngle)).mul(speed);
    }
}
