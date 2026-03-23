package gravitoids.entity.asteroid;

import gravitoids.entity.physics.PCore;
import gravitoids.math.Vec2;

import gravitoids.entity.Entity;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import java.io.IOException;
import java.util.ArrayList;

public class NormalAsteroid extends Asteroid {
    private static final BufferedImage ASTEROID_IMG;
    private static final String imgPath = "/resources/sprites/normalAsteroid.png";

    private final double rotationSpeed = 0.15;

    private double rotation = Math.PI * 1.5;

    static {
        try {
            BufferedImage raw = ImageIO.read(NormalAsteroid.class.getResourceAsStream(imgPath));
            int targetWidth = 20;
            int targetHeight = 20;
            Image scaled = raw.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            ASTEROID_IMG = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = ASTEROID_IMG.createGraphics();
            g2d.drawImage(scaled, 0, 0, null);
            g2d.dispose();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Scout sprite", e);
        }
    }

    public NormalAsteroid(Vec2 position) {
        super(createPCore(position));
    }

    private static PCore createPCore(Vec2 position) {
        Vec2 asteroidSize = new Vec2(ASTEROID_IMG.getWidth(), ASTEROID_IMG.getHeight());
        double mass = 20;
        PCore pCore = new PCore(position, asteroidSize, mass);
        return pCore;
    }

    @Override
    public void draw(Graphics2D g2d) {
        Vec2 position = this.getPCore().getPosition();
        Vec2 size = this.getPCore().getSize();

        int drawX = (int) (position.getX() - size.getX() / 2);
        int drawY = (int) (position.getY() - size.getY() / 2);

        AffineTransform transform = AffineTransform.getTranslateInstance(drawX, drawY);
        transform.rotate(rotation + Math.PI * 0.5, size.getX() / 2, size.getY() / 2);

        g2d.drawImage(ASTEROID_IMG, transform, null);
    }

    @Override
    public void update(ArrayList<Entity> entities) {
        this.rotate();
        this.getPCore().applyGravity(entities);
        this.getPCore().update();
    }

    private void rotate() {
        double twoPi = Math.PI * 2;
        this.rotation = (this.rotation + rotationSpeed + twoPi) % twoPi;
    }
}
