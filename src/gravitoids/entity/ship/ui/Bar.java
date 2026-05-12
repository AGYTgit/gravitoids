package gravitoids.entity.ship.ui;

import java.awt.Graphics2D;

import gravitoids.entity.Renderable;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

/**
 * UI class for resource bars
 */
public final class Bar implements Renderable {
    private final Img[] imgArr;

    private Vec2 position;
    private int length;

    /**
     * Creates a new Bar with given position, path, dir, count
     */
    public Bar(Vec2 position, String path, String dir, int count) {
        this.position = position;
        this.imgArr = new Img[count];
        this.length = this.imgArr.length;

        for (int i = 0; i < count; ++i) {
            String fullName = String.format("%s%s%d%s", path, dir, i + 1, ".png");
            this.imgArr[i] = new Img(fullName);
        }
    }

    /**
     * Updates visible length 
     */
    public void update(int length) {
        if (length < 0 || length > this.imgArr.length) {
            return;
        }
        this.length = length;
    }

    @Override
    public void draw(Graphics2D g2d) {
        if (this.length == 0) {
            return;
        }
        this.imgArr[this.length - 1].draw(g2d, this.position);
    }
}
