package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;
import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import java.util.ArrayList;

public class NormalAsteroid extends Asteroid implements Damageable {
    private static final Img IMG = new Img("/resources/sprites/normalAsteroid.png");
    static { IMG.rescale(20, 20); }

    private static final double MAX_HEALTH_CAPACITY = 10;

    private final double rotationSpeed = 0.15;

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
        BufferedImage rotated = IMG.getRotated(this.rotation);
        Vec2 position = this.getPCore().getPosition();
        g2d.drawImage(rotated, (int) position.getX(), (int) position.getY(), null);
    }

    @Override
    public void update(ArrayList<Entity> entities) {
        this.rotate();
        this.getPCore().update();
    }

    @Override
    public void takeDamage(double value) {
        this.health -= value;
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
