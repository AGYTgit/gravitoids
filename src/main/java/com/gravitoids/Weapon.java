package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Color;

import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Weapon {
    private Vector2D positionOffset;
    private final int damage;
    private final int fireRate;
    private final int maxAmma;
    private int currentAmma;
    private Dimension bulletDimension;
    private Color bulletColor = Color.ORANGE;
    private ArrayList<Bullet> bullets = new ArrayList<Bullet>();

    public Weapon(Vector2D positionOffset, int damage, int fireRate, int maxAmma, Dimension bulletDimension) {
        this.positionOffset = positionOffset;
        this.damage = damage;
        this.fireRate = fireRate;
        this.maxAmma = maxAmma;
        this.currentAmma = maxAmma;
        this.bulletDimension = bulletDimension;
    }

    public void move() {
        for (Bullet bullet : this.bullets) {
            bullet.move();
        }
    }

    public void shoot(PCore pCore, int rotation) {
        // :TODO add position offset to bullet position
        Vector2D velocity = new Vector2D(
            Math.sin(Math.toRadians(rotation + 90)),
            (-1) * Math.cos(Math.toRadians(rotation + 90))
        );
        this.bullets.add(new Bullet(new PCore(pCore.getPosition(), velocity, 10, 10, true), this.bulletDimension, this.bulletColor));
        this.currentAmma--;
    }

    public void reload() {
        this.currentAmma = this.maxAmma;
    }

    public void draw(Graphics2D g2d) {
        for (Bullet bullet : this.bullets) {
            bullet.draw(g2d);
        }
    }
}
