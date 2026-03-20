package gravitoids.entity.physics;

import gravitoids.math.Vec2;

public class PCore {
    private Vec2 position;
    private Vec2 velocity;
    private Vec2 acceleration;
    private Vec2 size;

    public PCore(Vec2 position, Vec2 size) {
        this.position = position;
        this.size = size;
        this.velocity = new Vec2();
        this.acceleration = new Vec2();
    }

    public Vec2 getPosition() {
        return this.position;
    }

    public Vec2 getVelocity() {
        return this.velocity;
    }

    public Vec2 getSize() {
        return this.size;
    }

    public void addVelocity(Vec2 velocity) {
        this.velocity = this.velocity.add(velocity);
    }

    public void addAcceleration(Vec2 acceleration) {
        this.acceleration = this.acceleration.add(acceleration);
    }

    public void applyDrag(float magnitude) {
        if (magnitude < 0 || magnitude > 1) {
            throw new IllegalArgumentException("Magnitude must be between 0 and 1, got: " + magnitude);
        }
        this.velocity = this.velocity.mul(magnitude);
    }

    public void update() {
        this.velocity = this.velocity.add(this.acceleration);
        this.acceleration = new Vec2();
        this.position = this.position.add(this.velocity);
    }
}
