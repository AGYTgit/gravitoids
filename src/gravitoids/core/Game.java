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
import gravitoids.core.adapters.ShipKeyAdapter;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import java.util.ArrayList;

public final class Game extends JPanel {
    private static final java.awt.Font TIMER_FONT = new java.awt.Font("JetBrains Mono", java.awt.Font.PLAIN, 24);
    private static final String TEXT_COLOR = "#cdd6f4";

    private ShipKeyAdapter keyAdapter;

    private Vec2 screenSize;
    private Thread gameLoop;
    private boolean isRunning = false;

    private long gameStartTime;

    private Ship ship;

    private ArrayList<Entity> entities;

    public Game(Vec2 screenSize) {
        this.screenSize = screenSize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();

        this.addKeyListener(new GameKeyAdapter(this));

        this.keyAdapter = new ShipKeyAdapter(null);
        this.addKeyListener(this.keyAdapter);

        this.initToDefaultState();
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

        drawTimer(g2d);
    }

    private void drawTimer(Graphics2D g2d) {
        long elapsedMillis = System.currentTimeMillis() - this.gameStartTime;
        long totalSeconds = elapsedMillis / 1000;

        String timeText = String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);

        g2d.setColor(Color.decode(TEXT_COLOR));
        g2d.setFont(TIMER_FONT);

        // Calculate centering
        java.awt.FontMetrics metrics = g2d.getFontMetrics();
        int x = (int) ((screenSize.getX() - metrics.stringWidth(timeText)) / 2);
        int y = metrics.getAscent() + 10;

        g2d.drawString(timeText, x, y);
    }

    public void initToDefaultState() {
        this.entities = new ArrayList<Entity>();

        this.createShip();

        this.entities.add((Entity) new NormalAsteroid(new Vec2(300, 300), new Vec2(), 20)); // NOTE: temporary
        this.entities.add((Entity) new NormalAsteroid(new Vec2(500, 300), new Vec2(), 20)); // NOTE: temporary
                                                                                            //
        this.gameStartTime = System.currentTimeMillis();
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
        this.keyAdapter.setController((Controllable) this.ship.getShicController());
    }

    private void updateEntities() {
        for (int i = 0; i < this.entities.size(); ++i) {
            Entity entity = this.entities.get(i);
            if (entity == null) {
                continue;
            }
            entity.update();
            PCore.applyGravityBetweenMultiple(entities);
            CollisionHandler.handleCollisionBetweenMultiple(entities);
            entities.removeIf(e -> e instanceof Damageable damageable && !damageable.isAlive());
        }

        if (!this.ship.isAlive()) {
            // this.isRunning = false;
            this.initToDefaultState();
        }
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
                    tickST = System.nanoTime();
                    // System.out.printf("tps\n");
                    this.updateEntities();
                }

                if (frameDT >= FPSDelay) {
                    frameST = System.nanoTime();
                    // System.out.printf("fps\n");
                    this.repaint();
                }
            }
        }, "GameLoopThread");
    }
}
