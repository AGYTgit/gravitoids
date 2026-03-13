package gravitoids.entity.ship;

import gravitoids.entity.physics.PCore;
import gravitoids.math.Vec2;

import java.awt.Graphics2D;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Scout implements Ship {
    private BufferedImage shipImg;
    private PCore pCore;

    public Scout(Vec2 screenSize) {
        String path = "/sprites/ship.png";
        try {
            this.shipImg = ImageIO.read(getClass().getResourceAsStream(path));
        } catch (IOException e) {
            System.out.printf("Error: couldn't open image at: %s", path);
            e.printStackTrace();
        }

        this.pCore = new PCore(screenSize.div(2));
    }

    @Override
    public void draw(Graphics2D g2d) {
        int drawX = (int) (pCore.getPosition().getX() + this.shipImg.getWidth());
        int drawY = (int) (pCore.getPosition().getY() + this.shipImg.getHeight());
        g2d.drawImage(this.shipImg, drawX, drawY, null);
    }
}
