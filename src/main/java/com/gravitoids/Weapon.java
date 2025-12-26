package com.gravitoids;

import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Weapon {
    private final Vector2D screenSize;

    private Vector2D positionOffset;
    private final int damage;
    private final int fireRate;
    private final int maxAmma;
    private int currentAmma;
    private int bulletRadius;
    private List<Bullet> bulletList;

    public Weapon(Vector2D screenSize, Vector2D positionOffset, int damage, int fireRate, int maxAmma, int bulletRadius, List<Bullet> bulletList) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.damage = damage;
        this.fireRate = fireRate;
        this.maxAmma = maxAmma;
        this.currentAmma = maxAmma;
        this.bulletRadius = bulletRadius;
        this.bulletList = bulletList;
    }

    public void shoot(PCore shipPCore, int shipRotation) {
        this.addBullet(shipPCore, shipRotation);
        this.currentAmma--;
    }

    public void reload() {
        this.currentAmma = this.maxAmma;
    }

    private void addBullet(PCore shipPCore, int shipRotation) {
        // TODO: add position offset to bullet position
        int velocityMultiplier = 10;

        Vector2D velocity = new Vector2D(
            Math.sin(Math.toRadians(shipRotation + 90)),
            (-1) * Math.cos(Math.toRadians(shipRotation + 90))
        ).scalarMultiply(velocityMultiplier).add(shipPCore.getVelocity());

        synchronized (this.bulletList) {
            this.bulletList.add(
                new Bullet(
                    new PCore(
                        this.screenSize,
                        ObjectType.BULLET,
                        shipPCore.getPosition(),
                        velocity,
                        1,
                        2,
                        -3,
                        true,
                        PCoreSimulationStates.NO_PULL,
                        1,
                        1
                    ),
                this.bulletRadius
            ));
        }
    }
}
