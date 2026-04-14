package gravitoids.entity.ship.powerUp;

import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.Ship;
import gravitoids.entity.ship.ShipController;
import gravitoids.math.Vec2;

public final class Dash extends PowerUp {
    private static String NAME = "Dash";
    private static double DASH_LENGTH = 25;

    private boolean canDash = false;

    private Ship ship;

    public Dash(Ship ship, ShipController shipController) {
        super(NAME, shipController);
        this.ship = ship;
    }

    public void update() {
        this.setActive(this.getShipController().isSpecial());
        super.update();
    }

    @Override
    protected void action() { // NOTE: needs time limiter for usage, and use energy
        PCore shipPCore = this.ship.getPCore();
        Vec2 direction = new Vec2(
                Math.cos(this.ship.getRotation()),
                Math.sin(this.ship.getRotation()));
        shipPCore.setVelocity(new Vec2());
        shipPCore.setPosition(shipPCore.getPosition().add(direction.mul(DASH_LENGTH)));
    }
}
