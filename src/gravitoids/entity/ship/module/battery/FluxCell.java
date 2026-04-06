package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.ShipController;
import gravitoids.entity.ship.Ship;

public final class FluxCell extends Battery {
    private static final int OUTPUT = 7;
    private static final double MAX_CAPACITY = 10;
    private static final double RECHARGE_RATE = 0.1;
    private static final String name = "Flux Cell";

    private Ship ship;

	public FluxCell(Ship ship, ShipController shipController) {
        super(name, shipController, OUTPUT, MAX_CAPACITY, RECHARGE_RATE);
        this.ship = ship;
    }

    @Override
    protected void action() {}

    @Override
    protected void passiveAction() {
        this.recharge(RECHARGE_RATE);
    }
}
