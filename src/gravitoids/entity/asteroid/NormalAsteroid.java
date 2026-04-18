package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;
import gravitoids.entity.Damageable;

import java.awt.Graphics2D;

public class NormalAsteroid extends Asteroid implements Damageable {
    private static final Img IMG = new Img("/resources/sprites/asteroid/normalAsteroid.png");
    static { IMG.rescale(20, 20); }

    private static final double MAX_HEALTH_CAPACITY = 5;

    private double rotationSpeed = Math.random() / 10;

    private double rotation = Math.PI * 1.5;

    private double health = MAX_HEALTH_CAPACITY;

    public NormalAsteroid(Vec2 position, Vec2 velocity, double mass) {
        super(createPCore(position, velocity, mass));

        this.setCollidable(true);
    }

    private static PCore createPCore(Vec2 position, Vec2 velocity, double mass) {
        Vec2 asteroidSize = new Vec2(IMG.getWidth(), IMG.getHeight());
        PCore pCore = new PCore(position, velocity, asteroidSize, mass);
        return pCore;
    }

    @Override
    public void draw(Graphics2D g2d) {
        IMG.draw(g2d, this.getPCore().getPosition(), rotation);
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
        this.rotationSpeed = Math.random() / 10;
        System.out.printf("astr health: %f\n", this.health);
    }

    @Override
    public boolean isAlive() {
        return this.health > 0;
    }

    private void rotate() {
        double twoPi = Math.PI * 2;
        this.rotation = (this.rotation + rotationSpeed + twoPi) % twoPi;
    }
}
