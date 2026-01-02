package com.gravitoids;

import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Weapon {
    private Vector2D screenSize;

    private Vector2D positionOffset;
    private final int damage;
    private final int fireRate;
    private final int maxAmmo;
    private int currentAmmo;
    private int bulletRadius;
    private ArrayList<Bullet> bulletList;

    private long reloadTimeMs = 1000;
    private long reloadStartTimeMs = 0;

    // TODO: implement ammo and firerate logic
    public Weapon(Vector2D screenSize, Vector2D positionOffset, int damage, int fireRate, int maxAmmo, int bulletRadius, ArrayList<Bullet> bulletList) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.damage = damage;
        this.fireRate = fireRate;
        this.maxAmmo = maxAmmo;
        this.currentAmmo = maxAmmo;
        this.bulletRadius = bulletRadius;
        this.bulletList = bulletList;
    }

    public int getAmmo() {
        return this.currentAmmo;
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
    }

    public void update() {
        if (this.currentAmmo > 0) {
            return;
        }

        if (this.reloadStartTimeMs + this.reloadTimeMs > System.currentTimeMillis()) {
            return;
        }

        System.out.printf("reload: %d %d\n", this.reloadStartTimeMs + this.reloadTimeMs, System.currentTimeMillis());

        this.currentAmmo = this.maxAmmo;
    }

    public void shoot(PCore shipPCore, int shipRotation) {
        if (this.currentAmmo <= 0) {
            return;
        }

        System.out.printf("shoot\n");
        this.addBullet(shipPCore, shipRotation);
        this.currentAmmo--;

        if (this.currentAmmo <= 0) {
            this.reloadStartTimeMs = System.currentTimeMillis();
            System.out.printf("%d\n", this.reloadStartTimeMs);
        }
    }

    public void reload() {
        this.currentAmmo = this.maxAmmo;
    }

    private void addBullet(PCore shipPCore, int shipRotation) {
        // TODO: add position offset to bullet position
        int velocityMultiplier = 10;

        Vector2D velocity = new Vector2D(
            Math.sin(Math.toRadians(shipRotation + 90)),
            (-1) * Math.cos(Math.toRadians(shipRotation + 90))
        ).scalarMultiply(velocityMultiplier).add(shipPCore.getVelocity());

        this.bulletList.add(
            new Bullet(new PCore(
                this.screenSize,
                ObjectType.BULLET,
                shipPCore.getPosition(),
                velocity,
                1,
                this.bulletRadius,
                -3,
                true,
                PCoreSimulationStates.NO_PULL,
                1,
                1
            )
        ));
    }
}
