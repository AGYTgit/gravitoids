package gravitoids.entity.ship.ui;

import java.awt.Graphics2D;

import gravitoids.core.ScreenSize;
import gravitoids.entity.Renderable;
import gravitoids.entity.ship.ShipController;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

public final class ShipUi implements Renderable {
    private static final String UI_PATH = "/resources/sprites/ship/ui/";
    private static final Img BG = new Img("/resources/sprites/ship/ui/bg.png");

    private static final int IMG_WIDTH = 280;
    private static final int IMG_HEIGHT = 48;

    private final Bar bar1;
    private final Bar bar2;
    private final Bar bar3;
    private final Bar bar4;
    private final Bar bar5;

    static {
        BG.rescale(IMG_WIDTH, IMG_HEIGHT);
    }

    private ShipController sc;
    private Vec2 position;

    public ShipUi(ShipController sc) {
        this.sc = sc;

        this.position = new Vec2(
                ScreenSize.getWidth() / 2,
                ScreenSize.getHeight() - IMG_HEIGHT / 2);
        this.bar1 = new Bar(position, UI_PATH, "fg-red-", 5, IMG_WIDTH, IMG_HEIGHT); //: NOTE:
        this.bar2 = new Bar(position, UI_PATH, "fg-blue-", 5, IMG_WIDTH, IMG_HEIGHT);
        this.bar3 = new Bar(position, UI_PATH, "fg-purple-", 5, IMG_WIDTH, IMG_HEIGHT);
        this.bar4 = new Bar(position, UI_PATH, "fg-purple2-", 5, IMG_WIDTH, IMG_HEIGHT);
        this.bar5 = new Bar(position, UI_PATH, "fg-yellow-", 2, IMG_WIDTH, IMG_HEIGHT);
    }

    public void update() {
        this.position = new Vec2(
                ScreenSize.getWidth() / 2,
                ScreenSize.getHeight() - IMG_HEIGHT / 2);

        this.bar1.update(this.position, (int) Math.ceil(this.sc.getShield().getHealthCapacity())); // NOTE: needs mapping for length
        this.bar2.update(this.position, (int) Math.ceil(this.sc.getShield().getShieldCapacity()));
        this.bar3.update(this.position, 5);
        this.bar4.update(this.position, 5);
        this.bar5.update(this.position, 2);
    }

    @Override
    public void draw(Graphics2D g2d) {
        BG.draw(g2d, this.position);

        this.bar1.draw(g2d);
        this.bar2.draw(g2d);
        this.bar3.draw(g2d);
        this.bar4.draw(g2d);
        this.bar5.draw(g2d);
    }
}
