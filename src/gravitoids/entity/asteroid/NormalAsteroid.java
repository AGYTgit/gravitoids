package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;
import gravitoids.core.ScreenSize;
import gravitoids.entity.Damageable;

import java.awt.Graphics2D;

/**
 * Normal asteroid, most common
 */
public class NormalAsteroid extends Asteroid implements Damageable {
    private static final Img IMG = new Img("/resources/sprites/asteroid/normalAsteroid.png");
    static {
        IMG.rescale(25, 25);
    }

    private static final double SPAWN_WEIGHT = 70.0;
    private static final double MAX_HEALTH_CAPACITY = 5;
    private static final double MASS = 15;
    private static final double SPEED_MULTIPLIER = 0.75;
    private static final double ROTATION_SPEED_DIVISOR = 15;

    private double health = MAX_HEALTH_CAPACITY;
    private double rotationSpeed = Math.random() / ROTATION_SPEED_DIVISOR;
    private double rotation = 0;

    /**
     * Creates NormalAsteroid at given position
     */
    public NormalAsteroid(Vec2 position) {
        super(createPCore(position));
    }

    private static PCore createPCore(Vec2 position) {
        Vec2 velocity = generateRandomVelocityAB(
                position,
                ScreenSize.getSize().div(2));
        Vec2 asteroidSize = new Vec2(IMG.getWidth(), IMG.getHeight());
        PCore pCore = new PCore(position, velocity, asteroidSize, MASS);
        return pCore;
    }

    private static Vec2 generateRandomVelocityAB(Vec2 source, Vec2 target) {
        Vec2 direction = target.sub(source).normalize();
        double angle = direction.toRadians();

        double spread = Math.toRadians(10);
        double randomAngleOffset = (Math.random() * 2 - 1) * spread;

        double randomizedAngle = angle + randomAngleOffset;
        double speed = Math.random() * SPEED_MULTIPLIER + 1;

        return new Vec2(
                Math.cos(randomizedAngle),
                Math.sin(randomizedAngle)).mul(speed);
    }

    /**
     * Gets weight for choosing which asteroid to spawn
     */
    public static double getSpawnWeight() {
        return SPAWN_WEIGHT;
    }

    @Override
    public void draw(Graphics2D g2d) {
        IMG.draw(g2d, this.getPCore().getPosition(), this.rotation);
    }

    @Override
    public void update() {
        super.update();
        this.rotate();
        this.getPCore().update();
    }

    @Override
    public void takeDamage(double value) {
        this.health -= value;
        this.rotationSpeed = Math.random() / ROTATION_SPEED_DIVISOR;
    }

    @Override
    public boolean isAlive() {
        return this.health > 0;
    }

    private void rotate() {
        double twoPi = Math.PI * 2;
        this.rotation = (this.rotation + this.rotationSpeed + twoPi) % twoPi;
    }
}
