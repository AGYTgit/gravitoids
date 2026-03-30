package gravitoids.entity.ship.module;

import gravitoids.entity.ship.ModuleController;

public abstract class Module {
    private final ModuleController moduleController;
    private boolean active = false;

    protected Module(ModuleController moduleController) {
        this.moduleController = moduleController;
    }

    protected ModuleController getModuleController() {
        return this.moduleController;
    }

    protected boolean isActive() {
        return this.active;
    }

    protected void setActive(boolean state) {
        this.active = state;
    }

    protected abstract void action();
    public abstract void update();
}
