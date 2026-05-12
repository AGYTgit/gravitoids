package gravitoids.entity.ship;

/**
 * Used by ship modules to specify that the module uses energy per action (i.e. shooting)
 */
public interface ICostsEnergy {
    double getEnergyCost();
}
