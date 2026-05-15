package gravitoids.core;

import gravitoids.entity.Controllable;
import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.Renderable;
import gravitoids.entity.asteroid.AsteroidSpawner;
import gravitoids.entity.physics.CollisionHandler;
import gravitoids.entity.physics.PCore;
import gravitoids.entity.ship.Ship;
import gravitoids.core.overlay.GameOverOverlay;
import gravitoids.core.overlay.PauseOverlay;
import gravitoids.core.overlay.StartOverlay;
import gravitoids.core.adapters.ShipKeyAdapter;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

/**
 * The game panel containing GameLoopThread onto which is everything drawn
 */
public final class Game extends JPanel {
    private static final Font FONT = new java.awt.Font("JetBrains Mono", java.awt.Font.PLAIN, 24);
    private static final String TEXT_COLOR_HEX = "#cdd6f4";

    private int fps = 0;
    private long lastFpsUpdateNs = 0;
    private String displayedFpsText = "";

    private ShipKeyAdapter keyAdapter;

    private Thread gameLoop;
    private boolean isRunning = false;

    private long totalElapsedMillis = 0;
    private long lastTickTimeMs;

    private static Ship ship;
    private static ArrayList<Entity> entities;
    private AsteroidSpawner asteroidSpawner;

    private GameState gameState;
    private StartOverlay startOverlay = new StartOverlay();
    private PauseOverlay pauseOverlay = new PauseOverlay();
    private GameOverOverlay gameOverOverlay = new GameOverOverlay();

    /**
     * Creates a new Game
     */
    public Game() {
        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.setupGameLoop();

        this.addKeyListener(new KeyAdapter() {
            /**
             * Handles overlay controls
             */
            @Override
            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();
                switch (Game.this.gameState) {
                    case GameState.START_OVERLAY: {
                        if (key == KeyEvent.VK_SPACE) {
                            Game.this.initToDefaultState();
                            Game.this.start();
                            Game.this.gameState = GameState.PLAYING;
                        } else if (key == KeyEvent.VK_BACK_SPACE) {
                            System.exit(0);
                        }
                        break;
                    } case GameState.PAUSE_OVERLAY: {
                        if (key == KeyEvent.VK_ESCAPE) {
                            Game.this.gameState = GameState.PLAYING;
                        } else if (key == KeyEvent.VK_BACK_SPACE) {
                            Game.this.initToDefaultState();
                            Game.this.gameState = GameState.START_OVERLAY;
                        }
                        break;
                    } case GameState.GAME_OVER_OVERLAY: {
                        if (key == KeyEvent.VK_SPACE) {
                            Game.this.initToDefaultState();
                            Game.this.start();
                            Game.this.gameState = GameState.PLAYING;
                        } else if (key == KeyEvent.VK_BACK_SPACE) {
                            Game.this.gameState = GameState.START_OVERLAY;
                        }
                        break;
                    } case GameState.PLAYING: {
                        if (key == KeyEvent.VK_ESCAPE) {
                            Game.this.gameState = GameState.PAUSE_OVERLAY;
                        }
                        break;
                    }
                }
            }
        });

        this.keyAdapter = new ShipKeyAdapter(null);
        this.addKeyListener(this.keyAdapter);

        Game.this.gameState = GameState.START_OVERLAY;
        this.initToDefaultState();

        this.isRunning = true;
        this.gameLoop.start();
    }

    /**
     * Gets all entities
     */
    public static ArrayList<Entity> getEntities() {
        return entities;
    }

    /**
     * Gets the ship
     */
    public static Ship getShip() {
        return ship;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        this.drawEntities(g2d);

        switch (this.gameState) {
            case GameState.START_OVERLAY -> this.startOverlay.draw(g2d, FONT, Color.decode(TEXT_COLOR_HEX));
            case GameState.PAUSE_OVERLAY -> this.pauseOverlay.draw(g2d, FONT, Color.decode(TEXT_COLOR_HEX));
            case GameState.GAME_OVER_OVERLAY -> this.gameOverOverlay.draw(g2d, FONT, Color.decode(TEXT_COLOR_HEX));
            case GameState.PLAYING -> {
                this.ship.drawUi(g2d);
            }
        }
        this.drawTimer(g2d);
        this.drawFps(g2d);
    }

    private void drawEntities(Graphics2D g2d) {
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

    private void drawTimer(Graphics2D g2d) {
        long totalSeconds = this.totalElapsedMillis / 1000;

        String timeText = String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);

        g2d.setColor(Color.decode(TEXT_COLOR_HEX));
        g2d.setFont(FONT);

        java.awt.FontMetrics metrics = g2d.getFontMetrics();
        int x = (int)((ScreenSize.getWidth() - metrics.stringWidth(timeText)) / 2);
        int y = metrics.getAscent() + 10;

        g2d.drawString(timeText, x, y);
    }

    private void drawFps(Graphics2D g2d) {
        long currentTime = System.nanoTime();
        this.fps++;

        if (currentTime - this.lastFpsUpdateNs >= 1000000000) {
            this.displayedFpsText = String.format("%d FPS", this.fps);

            this.fps = 0;
            this.lastFpsUpdateNs = currentTime;
        }

        g2d.setColor(Color.decode(TEXT_COLOR_HEX));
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
        this.totalElapsedMillis = 0;
    }

    private void start() {
        this.createShip();
    }

    private void addEntity(Entity entity) {
        entities.add(entity);
    }

    private void createShip() {
        this.ship = new Ship(this::addEntity);
        this.entities.add((Entity)ship);
        this.keyAdapter.setController((Controllable)this.ship.getShicController());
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

        if (this.ship != null && (!this.ship.isAlive() || this.ship.isOutOfBounds())) {
            this.gameState = GameState.GAME_OVER_OVERLAY;
            this.ship = null;
        }
    }

    private void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long frameST = System.nanoTime();
            long tickST = System.nanoTime();
            long frameDT = 0;
            long tickDT = 0;

            final long fpsTarget = 60;
            final long fpsDelay = 1000000000 / fpsTarget;
            final long tpsTarget = 50;
            final long tpsDelay = 1000000000 / tpsTarget;

            while (this.isRunning) {
                long startTime = System.nanoTime();
                frameDT = startTime - frameST;
                tickDT = startTime - tickST;

                if (frameDT >= fpsDelay) {
                    frameST = System.nanoTime();
                    this.repaint();
                }

                if (tickDT >= tpsDelay) {
                    long now = System.currentTimeMillis();
                    long delta = now - this.lastTickTimeMs;
                    this.lastTickTimeMs = now;

                    if (this.gameState == GameState.PLAYING ||
                            this.gameState == GameState.START_OVERLAY ||
                            this.gameState == GameState.GAME_OVER_OVERLAY) {
                        tickST = System.nanoTime();
                        this.asteroidSpawner.update();
                        this.updateEntities();
                    }
                    if (this.gameState == GameState.PLAYING) {
                        this.totalElapsedMillis += delta;
                    }
                }
            }
        }, "GameLoopThread");
    }
}
