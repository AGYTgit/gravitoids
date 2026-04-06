package gravitoids.core;

import gravitoids.math.Vec2;
import gravitoids.entity.Controllable;
import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.asteroid.NormalAsteroid;
import gravitoids.entity.physics.CollisionHandler;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.Ship;
import gravitoids.core.adapters.GameKeyAdapter;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import java.util.ArrayList;

public final class Game extends JPanel {
    private Vec2 screenSize;
    private Thread gameLoop;
    private boolean isRunning = false;

    private Ship ship;

    private ArrayList<Entity> entities = new ArrayList<Entity>();

    public Game(Vec2 screenSize) {
        this.screenSize = screenSize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();

        this.createShip();

        this.entities.add((Entity) new NormalAsteroid(new Vec2(300, 300), new Vec2(), 20)); // NOTE: temporary
        this.entities.add((Entity) new NormalAsteroid(new Vec2(500, 300), new Vec2(), 20)); // NOTE: temporary

        this.addKeyListener(new GameKeyAdapter((Controllable) this.ship.getShicController()));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (int i = 0; i < this.entities.size(); ++i) {
            Entity entity = this.entities.get(i);
            if (entity == null) {
                continue;
            }
            if (entity instanceof Renderable entityRenderable) {
               entityRenderable.draw(g2d);
            }
        }
    }

    public void startGameLoop() {
        this.isRunning = true;
        this.gameLoop.start();
    }

    public void addEntity(Entity entity) {
        entities.add(entity);
    }

    private void createShip() {
        this.ship = new Ship(this.screenSize, this::addEntity);
        this.entities.add((Entity) ship);
    }

    private void updateEntities() {
        for (int i = 0; i < this.entities.size(); ++i) {
            Entity entity = this.entities.get(i);
            if (entity == null) {
                continue;
            }
            entity.update(this.entities);
            PCore.applyGravityBetweenMultiple(entities);
            CollisionHandler.handleCollisionBetweenMultiple(entities);
            entities.removeIf(e -> e instanceof Damageable damageable && !damageable.isAlive());
        }

        // if (!this.ship.isAlive()) {
        //     this.isRunning = false;
        // }
    }

    private void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long tickST = System.nanoTime();
            long frameST = System.nanoTime();
            long tickDT = 0;
            long frameDT = 0;

            final long TPSTarget = 50;
            final long TPSDelay = 1000000000 / TPSTarget;
            final long FPSTarget = 240;
            final long FPSDelay = 1000000000 / FPSTarget;

            double fps = 0;

            while (this.isRunning) {
                long startTime = System.nanoTime();

                tickDT = startTime - tickST;
                frameDT = startTime - frameST;

                if (tickDT >= TPSDelay) {
                    // System.out.printf("tps\n");
                    this.updateEntities();
                    tickST = System.nanoTime();
                }

                if (frameDT >= FPSDelay) {
                    // System.out.printf("fps\n");
                    this.repaint();
                    frameST = System.nanoTime();
                }
            }
        }, "GameLoopThread");
    }
}
