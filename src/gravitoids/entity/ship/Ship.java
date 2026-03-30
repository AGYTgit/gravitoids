package gravitoids.entity.ship;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import gravitoids.entity.Controllable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.module.gyro.Gyro;
import gravitoids.entity.ship.module.gyro.LightFlywheel;
import gravitoids.entity.ship.module.thruster.Afterburner;
import gravitoids.entity.ship.module.thruster.Thruster;
import gravitoids.graphics.Img;
import gravitoids.math.Vec2;

// public abstract class Ship extends Entity implements Renderable, Controllable, Damageable {
public final class Ship extends Entity implements Renderable, Controllable {
    private static Img img = new Img("/resources/sprites/ship.png");

    private final ModuleController moduleController = new ModuleController();
    private Thruster thruster;
    private Gyro gyro;

    private double rotation = Math.PI * 1.5;

    public Ship(Vec2 screenSize) {
        super(createPCore(screenSize));
        img.rescale(20, 20);

        // this.modules.add(new FluxCell(this, this.moduleController));
        this.thruster = new Afterburner(this, this.moduleController);
        // this.stabilizer = new InertialDampener(this);
        this.gyro = new LightFlywheel(this, this.moduleController);
        // this.weapon = new KinecitAccelerator(this);
        // this.shield = new FluxArray(this);
    }

    private static PCore createPCore(Vec2 screenSize) {
        Vec2 screenCenter = screenSize.div(2);
        Vec2 size = new Vec2(img.getWidth(), img.getHeight());
        double mass = 20;
        return new PCore(screenCenter, size, mass);
    }

    public double getRotation() {
        return this.rotation;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    @Override
    public void draw(Graphics2D g2d) {
        BufferedImage rotated = img.rotate(this.rotation);
        Vec2 position = this.getPCore().getPosition();
        g2d.drawImage(rotated, (int) position.getX(), (int) position.getY(), null);
    }

    @Override
    public void update(ArrayList<Entity> entities) {
        this.thruster.update();
        this.gyro.update();

        this.getPCore().update();
    }

    @Override
    public void setUp(boolean state) { this.moduleController.setUp(state); }
    @Override
    public void setDown(boolean state) { this.moduleController.setDown(state); }
    @Override
    public void setLeft(boolean state) { this.moduleController.setLeft(state); }
    @Override
    public void setRight(boolean state) { this.moduleController.setRight(state); }
    @Override
    public void setSpace(boolean state) { this.moduleController.setSpace(state); }
    @Override
    public void setSpecial(boolean state) { this.moduleController.setSpecial(state); }
}
