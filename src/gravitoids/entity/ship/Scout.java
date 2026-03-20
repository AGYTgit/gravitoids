package gravitoids.entity.ship;

import gravitoids.entity.physics.PCore;
import gravitoids.math.Vec2;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Scout extends Ship {
    private static final BufferedImage SHIP_IMG;

    private static final float DRAG_MAGNITUDE = 0.01f;  // 0 - 1
    private static final float THRUST_STRENGTH = 0.35f; // -/-
    private static final float TOP_SPEED = 0.35f;       // -/-
    private static final float BRAKE_STRENGTH = 1f;     // -/-
    private static final float GYRO_STRENGTH = 0.015f;  // -/-

    private double rotation = Math.PI * 1.5;

    static {
        try {
            BufferedImage raw = ImageIO.read(Scout.class.getResourceAsStream("/sprites/ship.png"));
            int targetWidth = 20;
            int targetHeight = 20;
            Image scaled = raw.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            SHIP_IMG = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = SHIP_IMG.createGraphics();
            g2d.drawImage(scaled, 0, 0, null);
            g2d.dispose();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Scout sprite", e);
        }
    }

    public Scout(Vec2 screenSize) {
        super(createPCore(screenSize));
    }

    private static PCore createPCore(Vec2 screenSize) {
        Vec2 screenCenter = screenSize.div(2);
        Vec2 shipSize = new Vec2(SHIP_IMG.getWidth(), SHIP_IMG.getHeight());
        return new PCore(screenCenter, shipSize);
    }

    @Override
    public void draw(Graphics2D g2d) {
        Vec2 position = this.getPCore().getPosition();
        Vec2 size = this.getPCore().getSize();

        int drawX = (int) (position.getX() - size.getX() / 2);
        int drawY = (int) (position.getY() - size.getY() / 2);

        AffineTransform transform = AffineTransform.getTranslateInstance(drawX, drawY);
        transform.rotate(rotation + Math.PI * 0.5, size.getX() / 2, size.getY() / 2);

        g2d.drawImage(SHIP_IMG, transform, null);
    }

    @Override
    public void update() {
        this.applyDrag();

        this.thrust();
        this.brake();
        this.rotate();
        this.shoot();

        this.getPCore().update();
    }

    private void applyDrag() {
        boolean shieldsUp = true; // TODO: use shields once they are implemented
        if (shieldsUp) {
            this.getPCore().applyDrag(1 - DRAG_MAGNITUDE);
        }
    }

    private void thrust() {
        if (this.isThrusting()) {
            Vec2 velocity = new Vec2(
                    (float) Math.cos(this.rotation),
                    (float) Math.sin(this.rotation));
            this.getPCore().addAcceleration(velocity.mul(THRUST_STRENGTH));
            System.out.printf("thrust\n");
        }
    }

    private void brake() {
        if (this.isBraking()) {
            this.getPCore().applyDrag(1 - BRAKE_STRENGTH);
            System.out.printf("brake\n");
        }
    }

    private void rotate() {
        if (this.isRotatingCW() ^ this.isRotatingCCW()) {
            double twoPi = Math.PI * 2;

            if (this.isRotatingCW()) {
                this.rotation = (this.rotation + twoPi * GYRO_STRENGTH) % twoPi;
                System.out.printf("CW\n");
            } else {
                this.rotation = (this.rotation - twoPi * GYRO_STRENGTH + twoPi) % twoPi;
                System.out.printf("CCW\n");
            }
        }
    }

    private void shoot() {
        if (this.isShooting()) {
            System.out.printf("shooting\n");
        }
    }
}
