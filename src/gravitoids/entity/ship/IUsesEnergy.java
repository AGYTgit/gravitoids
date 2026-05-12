package gravitoids.entity.ship;

/**
 * Used by ship modules to specify that the module uses energy over time
 */
public interface IUsesEnergy {
    double getEnergyDrain();
}
