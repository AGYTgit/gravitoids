package gravitoids.graphics;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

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

    public void rescale(int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }

        Image scaled = this.img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage newImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2d = newImg.createGraphics();
        g2d.drawImage(scaled, 0, 0, null);
        g2d.dispose();

        this.img = newImg;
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
}
