package gravitoids.math;

/**
 * 2D vector used nearly everywhere
 */
public final class Vec2 {
    private final double x;
    private final double y;

    /**
     * Creates a new Vec2 with set x and y
     */
    public Vec2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new Vec2 with default values
     */
    public Vec2() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Gets the x value
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y value
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets angle of self
     */
    public double toRadians() {
        return -Math.atan2(this.x, this.y) + Math.PI / 2;
    }

    /**
     * Gets norm of self
     */
    public double norm() {
        return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }

    /**
     * Gets normalized vector of self
     */
    public Vec2 normalize() {
        double norm = this.norm();
        if (norm == 0) {
            return this;
        }
        return this.div(norm);
    }

    /**
     * Gets dot product with self and other
     */
    public double dot(Vec2 v) {
        return this.getX() * v.getX() + this.getY() * v.getY();
    }

    /**
     * Gets sum of self and other
     */
    public Vec2 add(Vec2 v) {
        if (v == null) {
            return this;
        }
        return new Vec2(
                this.getX() + v.getX(),
                this.getY() + v.getY());
    }

    /**
     * Gets difference of self and other
     */
    public Vec2 sub(Vec2 v) {
        if (v == null) {
            return this;
        }
        return new Vec2(
                this.getX() - v.getX(),
                this.getY() - v.getY());
    }

    /**
     * Gets sum of self and Vec2(x, 0)
     */
    public Vec2 addX(double x) {
        return new Vec2(
                this.getX() + x,
                this.getY());
    }

    /**
     * Gets sum of self and Vec2(0, y)
     */
    public Vec2 addY(double y) {
        return new Vec2(
                this.getX(),
                this.getY() + y);
    }

    /**
     * Gets product of self and other
     */
    public Vec2 mul(double multiplier) {
        return new Vec2(
                this.getX() * multiplier,
                this.getY() * multiplier);
    }

    /**
     * Gets quotient of self and other
     */
    public Vec2 div(double multiplier) {
        return new Vec2(
                this.getX() / multiplier,
                this.getY() / multiplier);
    }
}
