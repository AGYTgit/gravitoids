package gravitoids.math;

public final class Vec2 {
    private final double x;
    private final double y;

    public Vec2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vec2() {
        this.x = 0;
        this.y = 0;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getRadians() {
        return -Math.atan2(this.x, this.y) + Math.PI / 2;
    }

    public double norm() {
        return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }

    public Vec2 normalize() {
        double norm = this.norm();
        if (norm == 0) {
            return this;
        }
        return this.div(norm);
    }

    public double dot(Vec2 v) {
        return this.getX() * v.getX() + this.getY() * v.getY();
    }

    public Vec2 modX(int value) {
        return new Vec2((this.x + value) % value, this.y);
    }

    public Vec2 modY(int value) {
        return new Vec2(this.x, (this.y + value) % value);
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

    public Vec2 addX(double x) {
        return new Vec2(
                this.getX() + x,
                this.getY());
    }

    public Vec2 addY(double y) {
        return new Vec2(
                this.getX(),
                this.getY() + y);
    }

    public Vec2 mul(double multiplier) {
        return new Vec2(
                this.getX() * multiplier,
                this.getY() * multiplier);
    }

    public Vec2 div(double multiplier) {
        return new Vec2(
                this.getX() / multiplier,
                this.getY() / multiplier);
    }
}
