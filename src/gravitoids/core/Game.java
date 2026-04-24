package gravitoids.core;

import gravitoids.entity.Controllable;
import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.asteroid.AsteroidSpawner;
import gravitoids.entity.physics.CollisionHandler;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.Ship;
import gravitoids.core.adapters.ShipKeyAdapter;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public final class Game extends JPanel {
    private static final java.awt.Font FONT = new java.awt.Font("JetBrains Mono", java.awt.Font.PLAIN, 24);
    private static final String TEXT_COLOR = "#cdd6f4";

    private int fps = 0;
    private long lastFpsUpdateNs = 0;
    private String displayedFpsText = "0.00 FPS";

    private ShipKeyAdapter keyAdapter;

    private Thread gameLoop;
    private boolean isRunning = false;

    private long gameStartTime;

    private Ship ship;

    private ArrayList<Entity> entities;

    private AsteroidSpawner asteroidSpawner;

    public Game() {
        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    Game.this.initToDefaultState();
                }
            }
        });

        this.keyAdapter = new ShipKeyAdapter(null);
        this.addKeyListener(this.keyAdapter);

        this.initToDefaultState();

        this.isRunning = true;
        this.gameLoop.start();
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

        this.ship.drawUi(g2d);

        drawTimer(g2d);
        drawFps(g2d);
    }

    private void drawTimer(Graphics2D g2d) {
        long elapsedMillis = System.currentTimeMillis() - this.gameStartTime;
        long totalSeconds = elapsedMillis / 1000;

        String timeText = String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);

        g2d.setColor(Color.decode(TEXT_COLOR));
        g2d.setFont(FONT);

        java.awt.FontMetrics metrics = g2d.getFontMetrics();
        int x = (int) ((ScreenSize.getWidth() - metrics.stringWidth(timeText)) / 2);
        int y = metrics.getAscent() + 10;

        g2d.drawString(timeText, x, y);
    }

    private void drawFps(Graphics2D g2d) {
        long currentTime = System.nanoTime();
        this.fps++;

        if (currentTime - lastFpsUpdateNs >= 1000000000) {
            this.displayedFpsText = String.format("%d FPS", this.fps);

            this.fps = 0;
            this.lastFpsUpdateNs = currentTime;
        }

        g2d.setColor(Color.decode(TEXT_COLOR));
        g2d.setFont(FONT.deriveFont(12f));

        java.awt.FontMetrics metrics = g2d.getFontMetrics();
        int padding = 5;
        int x = padding;
        int y = metrics.getAscent() + padding;

        g2d.drawString(this.displayedFpsText, x, y);
    }

    private void initToDefaultState() {
        this.entities = new ArrayList<Entity>();
        this.asteroidSpawner = new AsteroidSpawner(this::addEntity);
        this.asteroidSpawner.setActive(true);

        this.createShip();

        this.gameStartTime = System.currentTimeMillis();
    }

    private void addEntity(Entity entity) {
        entities.add(entity);
    }

    private void createShip() {
        this.ship = new Ship(this::addEntity);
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
            entities.removeIf(e -> e.isOutOfBounds());
            entities.removeIf(e -> e instanceof Damageable damageable && !damageable.isAlive());
        }

        if (!this.ship.isAlive() || this.ship.isOutOfBounds()) {
            // this.isRunning = false; // NOTE: temporary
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

            while (this.isRunning) {
                long startTime = System.nanoTime();

                tickDT = startTime - tickST;
                frameDT = startTime - frameST;

                if (tickDT >= TPSDelay) {
                    tickST = System.nanoTime();
                    this.asteroidSpawner.update();
                    this.updateEntities();
                }

                if (frameDT >= FPSDelay) {
                    frameST = System.nanoTime();
                    this.repaint();
                }
            }
        }, "GameLoopThread");
    }
}
