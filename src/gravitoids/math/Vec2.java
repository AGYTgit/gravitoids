package gravitoids.math;

public final class Vec2 {
    private final float x;
    private final float y;

    public Vec2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public Vec2 div(float multiplier) {
        return new Vec2(
                this.getX() / multiplier,
                this.getY() / multiplier);
    }
}
