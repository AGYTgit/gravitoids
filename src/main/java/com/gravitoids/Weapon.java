package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Dimension;

import java.util.List;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Weapon {
    private Vector2D positionOffset;
    private final int damage;
    private final int fireRate;
    private final int maxAmma;
    private int currentAmma;
    private Dimension bulletDimension;
    private List<Bullet> bulletList;

    public Weapon(Vector2D positionOffset, int damage, int fireRate, int maxAmma, Dimension bulletDimension, List<Bullet> bulletList) {
        this.positionOffset = positionOffset;
        this.damage = damage;
        this.fireRate = fireRate;
        this.maxAmma = maxAmma;
        this.currentAmma = maxAmma;
        this.bulletDimension = bulletDimension;
        this.bulletList = bulletList;
    }

    public void shoot(PCore pCore, int rotation) {
        // TODO: add position offset to bullet position
        int velocityMultiplier = 10;

        Vector2D velocity = new Vector2D(
            Math.sin(Math.toRadians(rotation + 90)),
            (-1) * Math.cos(Math.toRadians(rotation + 90))
        ).scalarMultiply(velocityMultiplier).add(pCore.getVelocity());
        this.bulletList.add(new Bullet(new PCore(pCore.getPosition(), velocity, 1, 2, -3, true, PCoreSimulationStates.NO_PULL), this.bulletDimension));
        this.currentAmma--;
    }

    public void reload() {
        this.currentAmma = this.maxAmma;
    }
}
