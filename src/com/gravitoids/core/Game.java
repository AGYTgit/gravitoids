package com.gravitoids.core;

import com.gravitoids.math.Vec2;

import javax.swing.JPanel;

import java.awt.Color;

public final class Game extends JPanel {
    private Vec2 screensize;

    public Game(Vec2 screenSize) {
        this.screensize = screensize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);
    }
}
