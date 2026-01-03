package com.gravitoids;

import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Weapon that is created by the Ship which creates and shoots Bullets.
 */
public class Weapon {
    private Vector2D screenSize;

    private final int damage;
    private final int maxAmmo;
    private int currentAmmo;
    private int bulletRadius;
    private ArrayList<Bullet> bulletList;

    private long shootDelayMs;
    private long lastShootTimeMs = 0;

    private long reloadDelayMs = 1000;
    private long reloadStartTimeMs = 0;

    /**
     * Creates a new Weapon.
     * @param screenSize   [Vector2D] Current size of the game window.
     * @param damage       [int] The bullet's damage.
     * @param fireRate     [int] How fast the weapon can shoot.
     * @param maxAmmo      [int] How many bullets can by fired before reloading.
     * @param bulletRadius [int] The bullet's size, used for both it's image and collision manifold.
     * @param bulletList   [ArrayList<Bullet>] A reference to the list that holds all the bullets.
     */
    public Weapon(Vector2D screenSize, int damage, int fireRate, int maxAmmo, int bulletRadius, ArrayList<Bullet> bulletList) {
        this.screenSize = screenSize;
        this.damage = damage;
        this.shootDelayMs = 1000 / fireRate;
        this.maxAmmo = maxAmmo;
        this.currentAmmo = maxAmmo;
        this.bulletRadius = bulletRadius;
        this.bulletList = bulletList;
    }

    /**
     * Gets the currentAmmo.
     * @return [int] Current ammo.
     */
    public int getAmmo() {
        return this.currentAmmo;
    }

    /**
     * Updates screenSize.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
    }

    /**
     * Called on each tick, checks if the weapon can reload, if yes, reloads.
     */
    public void update() {
        if (this.currentAmmo > 0) {
            return;
        }

        long now = System.currentTimeMillis();

        if (this.reloadStartTimeMs + this.reloadDelayMs > now) {
            return;
        }

        this.currentAmmo = this.maxAmmo;
    }

    /**
     * Checks if the weapon can shoot, if yes, updates the lastShootTimeMs and calls the addBullet method.
     * @param shipPCore    [PCore] Ship's pCore passed down to the addBullet method.
     * @param shipRotation [int] Ship's rotation passed down to the addBullet method.
     */
    public void shoot(PCore shipPCore, int shipRotation) {
        if (this.currentAmmo <= 0) {
            return;
        }

        long now = System.currentTimeMillis();

        if (this.lastShootTimeMs + this.shootDelayMs > now) {
            return;
        }

        this.lastShootTimeMs = now;

        System.out.printf("shoot\n");
        this.addBullet(shipPCore, shipRotation);
        this.currentAmmo--;

        if (this.currentAmmo > 0) {
            return;
        }

        this.reloadStartTimeMs = now;
    }

    /**
     * Sets currentAmmo to maxAmmo.
     */
    private void reload() {
        this.currentAmmo = this.maxAmmo;
    }

    /**
     * Creates a new Bullet and adds it to the bulletList.
     * @param shipPCore    [PCore] Determines from where the bullet is fired.
     * @param shipRotation [int] Determines in what direction the bullet is fired.
     */
    private void addBullet(PCore shipPCore, int shipRotation) {
        int velocityMultiplier = 10;

        Vector2D velocity = new Vector2D(
            Math.sin(Math.toRadians(shipRotation + 90)),
            (-1) * Math.cos(Math.toRadians(shipRotation + 90))
        ).scalarMultiply(velocityMultiplier).add(shipPCore.getVelocity());

        this.bulletList.add(
            new Bullet(new PCore(
                this.screenSize,                // screenSize
                ObjectType.BULLET,              // type
                shipPCore.getPosition(),        // position
                velocity,                       // velocity
                1,                              // mass
                this.bulletRadius,              // radius
                -49,                            // gravityResistance
                true,                           // isCollision
                PCoreSimulationStates.NO_PULL,  // simulationState
                1                               // health
            )
        ));
    }
}
