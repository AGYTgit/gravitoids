package gravitoids.entity.ship.module;

public abstract class Module {
    private boolean active = false;

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean state) {
        this.active = state;
    }

    public abstract void action();
}
