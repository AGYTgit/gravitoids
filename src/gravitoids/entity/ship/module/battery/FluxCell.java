package gravitoids.entity.ship.module.battery;

import gravitoids.entity.ship.Ship;

public final class FluxCell extends Battery {
    private Ship ship;

	public FluxCell(Ship ship) {
        this.ship = ship;
    }

    @Override
    public void update() {
        if (!this.isActive()) {
            return;
        }
        this.setCapacity(this.getCapacity() + this.getRechargeRate());
    }
}
