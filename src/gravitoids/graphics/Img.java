package gravitoids.graphics;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

import gravitoids.math.Vec2;

/**
 * Wrapper for BufferedImage
 */
public final class Img {
    private BufferedImage img;

    /**
     * Creates new Img from path to file
     */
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

    /**
     * Rescales the inner BufferedImage by x/x
     */
    public void rescale(Vec2 size) {
        this.rescale((int)size.getX(), (int)size.getY());
    }

    /**
     * Rescales the inner BufferedImage by x/y
     * AI was used in this method.
     * Source: gemini.google.com
     */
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
    // -- end ---

    /**
     * Gets BufferedImage rotated by an angle (radians)
     * AI was used in this method.
     * Source: gemini.google.com
     */
    public BufferedImage getRotated(double rotation) {
        BufferedImage rotated = new BufferedImage(this.getWidth(), this.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = rotated.createGraphics();
        AffineTransform transform = AffineTransform.getRotateInstance(rotation + Math.PI * 0.5, this.getWidth() / 2.0,
                this.getHeight() / 2.0);
        g2d.drawImage(this.img, transform, null);
        g2d.dispose();
        return rotated;
    }
    // -- end ---

    /**
     * Gets BufferedImage
     */
    public BufferedImage getBufferedImage() {
        return this.img;
    }

    /**
     * Gets BufferedImage's width
     */
    public int getWidth() {
        return this.img.getWidth();
    }

    /**
     * Gets BufferedImage's height
     */
    public int getHeight() {
        return this.img.getHeight();
    }

    /**
     * Draws BufferedImage to given g2d at given position
     */
    public void draw(Graphics2D g2d, Vec2 position) {
        this.draw(g2d, position, 0);
    }

    /**
     * Draws BufferedImage to given g2d at given position with given angle (radians)
     */
    public void draw(Graphics2D g2d, Vec2 position, double rotation) {
        BufferedImage i = this.img;
        if (rotation != 0) {
            i = this.getRotated(rotation);
        }
        g2d.drawImage(
                i,
                (int)position.getX() - this.getWidth() / 2,
                (int)position.getY() - this.getHeight() / 2,
                null);
    }
}
