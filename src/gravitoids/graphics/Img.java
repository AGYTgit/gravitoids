package gravitoids.graphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

import gravitoids.math.Vec2;

public final class Img {
    private BufferedImage img;

    public Img(String path) {
        try (InputStream fp = getClass().getResourceAsStream(path)) {
            if (fp == null) {
                throw new IOException(String.format("Resource not found at: ", path));
            }
            this.img = ImageIO.read(fp);
        } catch (IOException e) {
            throw new RuntimeException(String.format("Failed to load sprite from: ", path), e);
        }
    }

    public void rescale(Vec2 size) {
        this.rescale((int) size.getX(), (int) size.getY());
    }

    public void rescale(int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }

        if (width == this.img.getWidth() && height == this.img.getHeight()) {
            return;
        }

        Image scaled = this.img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage newImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2d = newImg.createGraphics();
        g2d.drawImage(scaled, 0, 0, null);
        g2d.dispose();

        this.img = newImg;
    }

    public BufferedImage getRotated(double rotation) {
        BufferedImage rotated = new BufferedImage(this.getWidth(), this.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = rotated.createGraphics();
        AffineTransform transform = AffineTransform.getRotateInstance(rotation + Math.PI * 0.5, this.getWidth() / 2.0,
                this.getHeight() / 2.0);
        g2d.drawImage(this.img, transform, null);
        g2d.dispose();
        return rotated;
    }

    public BufferedImage getBufferedImage() {
        return this.img;
    }

    public int getWidth() {
        return this.img.getWidth();
    }

    public int getHeight() {
        return this.img.getHeight();
    }

    public void draw(Graphics2D g2d, Vec2 position) {
        this.draw(g2d, position, 0);
    }

    public void draw(Graphics2D g2d, Vec2 position, double rotation) {
        BufferedImage img = this.img;
        if (rotation != 0) {
            img = this.getRotated(rotation);
        }
        g2d.drawImage(
                img,
                (int) position.getX() - this.getWidth() / 2,
                (int) position.getY() - this.getHeight() / 2,
                null);
    }
}
