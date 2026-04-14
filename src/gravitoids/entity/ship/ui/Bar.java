package gravitoids.entity.ship.ui;

import java.awt.Graphics2D;

import gravitoids.entity.Renderable;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class Bar implements Renderable {
    private final Img imgArr[];

    private final int imgWidth;
    private final int imgHeight;

    private Vec2 position;
    private int length;

    public Bar(Vec2 position, String path, String partialName, int count, int width, int height) {
        this.position = position;
        this.imgArr = new Img[count];
        this.imgWidth = width;
        this.imgHeight = height;
        this.length = this.imgArr.length;

        for (int i = 0; i < count; ++i) {
            String fullName = String.format("%s%s%d%s", path, partialName, i + 1, ".png");
            this.imgArr[i] = new Img(fullName);
            this.imgArr[i].rescale(this.imgWidth, this.imgHeight);
        }
    }

    public void update(Vec2 position, int length) {
        this.position = position;

        if (length < 0 || length > this.imgArr.length) {
            return;
        }
        this.length = length;
    }

    @Override
    public void draw(Graphics2D g2d) {
        for (int i = 0; i < this.length; ++i) {
            this.imgArr[i].draw(g2d, this.position);
        }
    }
}
