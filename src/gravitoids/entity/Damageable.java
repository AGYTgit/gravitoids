package gravitoids.entity;

public interface Damageable {
    int getHealth();
    int getMaxHealth();
    void takeDamage(int damage);
}
