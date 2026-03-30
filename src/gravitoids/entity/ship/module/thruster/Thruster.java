package gravitoids.entity.ship.module.thruster;

import gravitoids.entity.ship.ModuleController;
import gravitoids.entity.ship.module.Module;

public abstract class Thruster extends Module {
    protected Thruster(ModuleController moduleController) {
        super(moduleController);
    }
}
