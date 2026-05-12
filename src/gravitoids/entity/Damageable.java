package gravitoids.entity;

/**
 * Provides methods for damage control for objects that extend Entity
 */
public interface Damageable {
    void takeDamage(double value);
    boolean isAlive();
}
