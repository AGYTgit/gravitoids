package com.gravitoids;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class ResourceBar {
    private Vector2D screenSize;

    private Vector2D position;
    private Vector2D positionOffset;

    private Vector2D bgSize;
    private Vector2D cellSize;
    private int sizeMultiplier;

    private int horizontalOffset;

    private int length;
    private int currentLength;

    private Image bgImage;
    private Image cellImage;

    public ResourceBar(Vector2D screenSize, Vector2D positionOffset, Vector2D bgSize, Vector2D cellSize, int sizeMultiplier, int horizontalOffset, int length, String bgImagePath, String cellImagePath) {
        this.screenSize = screenSize;
        this.positionOffset = positionOffset;
        this.bgSize = bgSize;
        this.cellSize = cellSize;
        this.sizeMultiplier = sizeMultiplier;
        this.horizontalOffset = horizontalOffset;
        this.length = length;
        this.currentLength = length;
        this.calculatePosition();
        this.bgImage = Toolkit.getDefaultToolkit().createImage(bgImagePath).getScaledInstance(
            (int)this.bgSize.getX() * sizeMultiplier,
            (int)this.bgSize.getY() * sizeMultiplier,
            0
        );
        this.cellImage = Toolkit.getDefaultToolkit().createImage(cellImagePath).getScaledInstance(
            (int)this.cellSize.getX() * sizeMultiplier,
            (int)this.cellSize.getY() * sizeMultiplier,
            0
        );
    }

    public void updateScreenSize(Vector2D screenSize) {
        this.screenSize = screenSize;
        this.calculatePosition();
    }

    public void update(int value) {
        this.currentLength = value;
    }

    public void addResource(int value) {
        int newLength = this.currentLength + value;
        if (newLength > length || newLength < 0) {
            return;
        }
        this.currentLength += newLength;
    }

    public void draw(Graphics2D g2d) {
        for (int i = 0; i < this.length; ++i) {
            int bgPosX = (int)(this.position.getX() + i * (this.bgSize.getX() + this.horizontalOffset) * this.sizeMultiplier );
            int bgPosY = (int)this.position.getY();
            g2d.drawImage(this.bgImage, bgPosX, bgPosY, null);
        }
        for (int i = 0; i < this.currentLength; ++i) {
            int cellPosX = (int)(this.position.getX() + ((this.bgSize.getY() - this.cellSize.getY()) / 2 + i * (this.bgSize.getX() + this.horizontalOffset)) * this.sizeMultiplier);
            int cellPosY = (int)(this.position.getY() + (this.bgSize.getY() - this.cellSize.getY()) / 2 * this.sizeMultiplier);
            g2d.drawImage(this.cellImage, cellPosX, cellPosY, null);
        }
    }

    private void calculatePosition() {
        this.position = new Vector2D(
            this.positionOffset.getX() * this.sizeMultiplier,
            this.screenSize.getY() + (this.positionOffset.getY() - this.bgSize.getY()) * this.sizeMultiplier
        );
    }
}
