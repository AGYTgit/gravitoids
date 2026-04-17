package gravitoids.entity.ship.ui;

import java.awt.Graphics2D;

import gravitoids.core.ScreenSize;
import gravitoids.entity.Renderable;
import gravitoids.entity.ship.ShipController;
import gravitoids.math.Vec2;

public final class ShipUi implements Renderable {
    private static final String UI_PATH = "/resources/sprites/ship/ui/";

    private static final int IMG_WIDTH = 126;
    private static final int IMG_HEIGHT = 18;
    private static final int GAP_SIZE = 4;

    private final Bar hpBar;
    private final Bar shieldBar;
    private final Bar energyBar;
    private final Bar ammoBar;

    private ShipController sc;

    public ShipUi(ShipController sc) {
        this.sc = sc;

        Vec2 bottomLeftPosition = new Vec2(IMG_WIDTH / 2, ScreenSize.getHeight() - IMG_HEIGHT / 2);
        Vec2 bottomRightPosition = new Vec2(ScreenSize.getWidth() - IMG_WIDTH / 2, ScreenSize.getHeight() - IMG_HEIGHT / 2);

        int health = this.sc.getShield().getMaxHealthCapacity();
        this.hpBar = new Bar(
                bottomLeftPosition,
                UI_PATH, "bars/red/",
                health);
        int shield = this.sc.getShield().getMaxShieldhCapacity();
        this.shieldBar = new Bar(
                bottomLeftPosition.addY(-IMG_HEIGHT - GAP_SIZE),
                UI_PATH, "bars/blue/",
                shield);
        int energy = this.sc.getBattery().getMaxCapacity();
        this.energyBar = new Bar(
                bottomRightPosition,
                UI_PATH, "bars/purple/",
                energy);
        int ammo = 5; // NOTE: temporary
        this.ammoBar = new Bar(
                bottomRightPosition.addY(-IMG_HEIGHT - GAP_SIZE),
                UI_PATH, "bars/purple/",
                ammo);
    }

    public void update() {
        this.hpBar.update((int) Math.ceil(this.sc.getShield().getHealthCapacity()));
        this.shieldBar.update((int) Math.floor(this.sc.getShield().getShieldCapacity()));
        this.energyBar.update((int) this.sc.getBattery().getCapacity());
        this.ammoBar.update(5);
    }

    @Override
    public void draw(Graphics2D g2d) {
        this.hpBar.draw(g2d);
        this.shieldBar.draw(g2d);
        this.energyBar.draw(g2d);
        // this.ammoBar.draw(g2d);
    }
}
