package gravitoids.math;

public final class Vec2 {
    private final float x;
    private final float y;

    public Vec2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vec2() {
        this.x = 0;
        this.y = 0;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public Vec2 add(Vec2 v) {
        if (v == null) {
            return this;
        }
        return new Vec2(
                this.getX() + v.getX(),
                this.getY() + v.getY());
    }

    public Vec2 sub(Vec2 v) {
        if (v == null) {
            return this;
        }
        return new Vec2(
                this.getX() - v.getX(),
                this.getY() - v.getY());
    }

    public Vec2 mul(float multiplier) {
        return new Vec2(
                this.getX() * multiplier,
                this.getY() * multiplier);
    }

    public Vec2 div(float multiplier) {
        return new Vec2(
                this.getX() / multiplier,
                this.getY() / multiplier);
    }
}
